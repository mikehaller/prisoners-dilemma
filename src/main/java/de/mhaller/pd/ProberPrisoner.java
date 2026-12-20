package de.mhaller.pd;

import java.util.Stack;

/**
 * A prisoner that starts with a probing sequence (C, D, D here; some
 * catalogs describe the Prober probing with D, C, C) and then plays
 * tit-for-tat, but exploits an opponent that has been cooperative for two
 * consecutive rounds with one final defection.
 *
 * <p>
 * The initial probe is (C, D, D). Afterwards, if the opponent's two most
 * recent answers were both {@link Answer#Cooperate}, this prisoner
 * betrays once; otherwise it defers to an internal
 * {@link TitForTatPrisoner}.
 * </p>
 *
 * @author Mike Haller
 */
public class ProberPrisoner extends AbstractPrisoner {

	private final Stack<Answer> myFutureAnswers = new Stack<Answer>();

	private final Stack<Answer> opponentAnswers = new Stack<Answer>();

	private final TitForTatPrisoner tft = new TitForTatPrisoner();

	/**
	 * Sets up the initial probing sequence (C, D, D) with the first played
	 * answer on top of the stack.
	 */
	public ProberPrisoner() {
		myFutureAnswers.push(Answer.Cooperate);
		myFutureAnswers.push(Answer.Defect);
		myFutureAnswers.push(Answer.Defect);
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Returns the next answer of the probing sequence while it lasts. Once
	 * exhausted, it defects if the opponent's two most recent answers were
	 * both {@link Answer#Cooperate}, otherwise it delegates to the
	 * embedded tit-for-tat prisoner.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (!myFutureAnswers.isEmpty())
			return myFutureAnswers.pop();

		if (opponentAnswers.get(1) == Answer.Cooperate
				&& opponentAnswers.get(2) == Answer.Cooperate) {
			return Answer.Defect;
		}

		return tft.choice();
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Records the opponent's answer for the internal tit-for-tat prisoner
	 * and pushes it onto the history stack.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		tft.tellOpponentsResult(lastOpponentsAnswer);
		opponentAnswers.push(lastOpponentsAnswer);
	}

}
