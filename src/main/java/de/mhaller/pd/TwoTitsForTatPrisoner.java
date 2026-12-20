package de.mhaller.pd;

/**
 * Two Tits for Tat (TFT2, Nowak): like {@link TitForTatPrisoner}, but it
 * retaliates only after the opponent has defected <em>twice</em> in a row.
 *
 * <p>
 * The extra tolerance filters out noise and accidental defections: a
 * single betrayal is forgiven, while sustained aggression is answered.
 * </p>
 *
 * @author Mike Haller
 */
public class TwoTitsForTatPrisoner extends AbstractPrisoner {

	private int consecutiveOpponentDefections;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Cooperates in the first round and as long as the opponent has not
	 * defected twice in a row; defects otherwise.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (getLastOpponentsAnswer() == Answer.None)
			return Answer.Cooperate;
		return consecutiveOpponentDefections >= 2 ? Answer.Defect : Answer.Cooperate;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Counts the opponent's consecutive defections; any cooperation resets
	 * the counter.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		if (lastOpponentsAnswer == Answer.Defect)
			consecutiveOpponentDefections++;
		else
			consecutiveOpponentDefections = 0;
	}

}