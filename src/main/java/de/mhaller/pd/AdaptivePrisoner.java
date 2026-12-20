package de.mhaller.pd;

/**
 * Adaptive: a score-maximising strategy that opens with the fixed
 * sequence C, C, C, C, C, C, D, D, D, D, D and then always plays the
 * choice (Cooperate or Defect) that yielded the better average score so
 * far, where the averages are re-computed after every move.
 *
 * <p>
 * "Score" means the utility of the sentence served, i.e. the negated
 * months of jail time (serving fewer months is better). Rounds with no
 * history for one of the choices count as a neutral score of zero.
 * Ties are resolved in favour of cooperation.
 * </p>
 *
 * @author Mike Haller
 */
public class AdaptivePrisoner extends AbstractPrisoner {

	/** Number of opening Cooperates. */
	public static final int OPENING_COOPERATIONS = 6;

	/** Number of opening Defects. */
	public static final int OPENING_DEFECTIONS = 5;

	private double cooperationScore;

	private int cooperationCount;

	private double defectionScore;

	private int defectionCount;

	private int round;

	private Answer myLast = Answer.None;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Plays the fixed opening sequence first; afterwards the choice with
	 * the better historical average utility is played.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (round < OPENING_COOPERATIONS) {
			round++;
			myLast = Answer.Cooperate;
			return Answer.Cooperate;
		}
		if (round < OPENING_COOPERATIONS + OPENING_DEFECTIONS) {
			round++;
			myLast = Answer.Defect;
			return Answer.Defect;
		}
		double avgCooperation = cooperationCount > 0 ? cooperationScore
				/ cooperationCount : 0;
		double avgDefection = defectionCount > 0 ? defectionScore
				/ defectionCount : 0;
		return avgCooperation >= avgDefection ? Answer.Cooperate
				: Answer.Defect;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Accumulates the utility (negated months) this prisoner received for
	 * its last move, keyed by that move.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		Answer myLast = this.myLast;
		if (myLast == Answer.None || lastOpponentsAnswer == Answer.None)
			return;
		int months;
		if (myLast == Answer.Cooperate
				&& lastOpponentsAnswer == Answer.Cooperate)
			months = Game.MINOR_CHARGE.months();
		else if (myLast == Answer.Defect
				&& lastOpponentsAnswer == Answer.Defect)
			months = Game.THREE_MONTH_SENTENCE.months();
		else if (myLast == Answer.Defect)
			months = Game.FREE.months();
		else
			months = Game.FULL_CHARGE.months();
		double utility = -months;
		if (myLast == Answer.Cooperate) {
			cooperationScore += utility;
			cooperationCount++;
		} else if (myLast == Answer.Defect) {
			defectionScore += utility;
			defectionCount++;
		}
	}

}
