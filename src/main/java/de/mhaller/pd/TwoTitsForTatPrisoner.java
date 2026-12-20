package de.mhaller.pd;

/**
 * Two Tits for Tat as commonly used in the literature (Nowak), known as
 * <em>Tit for Two Tats</em> (TFTT) in the strategy taxonomy of the
 * Stanford Encyclopedia of Philosophy: like {@link TitForTatPrisoner}, but
 * it retaliates only after the opponent has defected <em>twice</em> in a
 * row.
 *
 * <p>
 * Note the naming trap: the SEP table also lists a different strategy,
 * <em>TTFT</em> ("Two Tits for Tat"), which <em>doubles its retaliation</em>
 * by defecting twice after being defected against. This class implements
 * the tolerant TFTT, not the doubled TTFT.
 * </p>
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
