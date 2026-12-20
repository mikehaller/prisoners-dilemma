package de.mhaller.pd;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Adaptive Pavlov (APavlov): the highest scoring strategy of the 2005
 * reprise of Axelrod's iterated Prisoner's Dilemma tournament.
 *
 * <p>
 * It plays {@link TitForTatPrisoner} for the first
 * {@link #IDENTIFICATION_ROUNDS} moves and then identifies the opponent
 * by a rule-based mechanism, using the opponent's last
 * {@link #IDENTIFICATION_ROUNDS} moves:
 * </p>
 * <ul>
 * <li>no defection in the window &rarr; <b>cooperative</b>: play TFT;</li>
 * <li>more than {@link #ALLD_THRESHOLD} defections in the window &rarr;
 * <b>AllD type</b>: defect always;</li>
 * <li>exactly {@link #STFT_THRESHOLD} defections in the window &rarr;
 * <b>STFT type</b>: play {@link TwoTitsForTatPrisoner} (TFTT) in order
 * to recover mutual cooperation;</li>
 * <li>everything else &rarr; <b>random type</b>: defect always.</li>
 * </ul>
 *
 * <p>
 * To deal with opponents that change their behaviour, the average
 * sentence is checked every {@link #IDENTIFICATION_ROUNDS} rounds: if it
 * is worse (higher, in months) than {@link #MONTHS_THRESHOLD}, the
 * identification is restarted on the current window.
 * </p>
 *
 * @author Mike Haller
 */
public class APavlovPrisoner extends AbstractPrisoner {

	/** Length of the observation window and of the TFT opening phase. */
	public static final int IDENTIFICATION_ROUNDS = 6;

	/** More than this many defections in the window mean AllD type. */
	public static final int ALLD_THRESHOLD = 4;

	/** Exactly this many defections in the window mean STFT type. */
	public static final int STFT_THRESHOLD = 3;

	/**
	 * Average months per round above which the identification is
	 * restarted.
	 */
	public static final double MONTHS_THRESHOLD = 2.0;

	/** How the opponent is currently exploited. */
	enum OpponentType {
		COOPERATIVE, ALL_D, STFT, RANDOM
	}

	private final Deque<Answer> window = new ArrayDeque<Answer>();

	private OpponentType type = null;

	private int round;

	private double monthsSinceCheck;

	private int roundsSinceCheck;

	private Answer myLast = Answer.None;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Plays TFT during the opening phase, then behaves according to the
	 * identified opponent type.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (round < IDENTIFICATION_ROUNDS) {
			Answer opening = tft();
			myLast = opening;
			round++;
			return opening;
		}
		if (type == null)
			identify();
		round++;

		// periodically re-check whether the identification is still valid
		roundsSinceCheck++;
		if (roundsSinceCheck >= IDENTIFICATION_ROUNDS) {
			if (monthsSinceCheck / roundsSinceCheck > MONTHS_THRESHOLD)
				identify();
			roundsSinceCheck = 0;
			monthsSinceCheck = 0;
		}

		Answer choice;
		switch (type) {
		case ALL_D:
		case RANDOM:
			choice = Answer.Defect;
			break;
		case STFT:
			choice = tftt();
			break;
		case COOPERATIVE:
		default:
			choice = tft();
			break;
		}
		myLast = choice;
		return choice;
	}

	private Answer tft() {
		Answer last = getLastOpponentsAnswer();
		if (last == Answer.None)
			return Answer.Cooperate;
		return last == Answer.Defect ? Answer.Defect : Answer.Cooperate;
	}

	private Answer tftt() {
		// TFT with a forgiving window: cooperate unless the opponent
		// defected in both of its last two moves.
		return getLastTwoOpponentsDefections() ? Answer.Defect
				: Answer.Cooperate;
	}

	private boolean getLastTwoOpponentsDefections() {
		if (window.size() < 2)
			return false;
		Object[] recent = window.toArray();
		return recent[recent.length - 1] == Answer.Defect
				&& recent[recent.length - 2] == Answer.Defect;
	}

	private void identify() {
		int defections = 0;
		for (Answer answer : window)
			if (answer == Answer.Defect)
				defections++;
		if (defections == 0)
			type = OpponentType.COOPERATIVE;
		else if (defections > ALLD_THRESHOLD)
			type = OpponentType.ALL_D;
		else if (defections == STFT_THRESHOLD)
			type = OpponentType.STFT;
		else
			type = OpponentType.RANDOM;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Slides the identification window and infers the own sentence of the
	 * last round (from the own answer and the opponent's revealed answer)
	 * for the periodic re-check of the identification.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		window.addLast(lastOpponentsAnswer);
		if (window.size() > IDENTIFICATION_ROUNDS)
			window.removeFirst();
		if (myLast != Answer.None
				&& lastOpponentsAnswer != Answer.None) {
			if (myLast == Answer.Cooperate
					&& lastOpponentsAnswer == Answer.Cooperate)
				monthsSinceCheck += Game.MINOR_CHARGE.months();
			else if (myLast == Answer.Defect
					&& lastOpponentsAnswer == Answer.Defect)
				monthsSinceCheck += Game.THREE_MONTH_SENTENCE.months();
			else if (myLast == Answer.Defect)
				monthsSinceCheck += Game.FREE.months();
			else
				monthsSinceCheck += Game.FULL_CHARGE.months();
		}
	}

}
