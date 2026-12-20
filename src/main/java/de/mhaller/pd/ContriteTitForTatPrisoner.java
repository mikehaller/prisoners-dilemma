package de.mhaller.pd;

/**
 * Contrite Tit for Tat (CTFT): identical to {@link TitForTatPrisoner}
 * when nobody makes mistakes. In a noisy environment, once it receives
 * the temptation payoff because of an error (it defected while the
 * opponent cooperated), it "apologises" by choosing to cooperate for
 * {@link #APOLOGY_ROUNDS} rounds in order to recover mutual cooperation.
 *
 * <p>
 * During the apology it keeps cooperating even if the opponent defects;
 * plain TFT would retaliate immediately there.
 * </p>
 *
 * @author Mike Haller
 */
public class ContriteTitForTatPrisoner extends AbstractPrisoner {

	/** Apology (cooperation) rounds after receiving T. */
	public static final int APOLOGY_ROUNDS = 2;

	private int apologizeLeft;

	private Answer myLast = Answer.None;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Plays tit-for-tat, except that after receiving the temptation
	 * payoff it cooperates for {@link #APOLOGY_ROUNDS} rounds.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (apologizeLeft > 0) {
			apologizeLeft--;
			myLast = Answer.Cooperate;
			return Answer.Cooperate;
		}
		Answer last = getLastOpponentsAnswer();
		Answer choice;
		if (last == Answer.None)
			choice = Answer.Cooperate;
		else if (last == Answer.Defect)
			choice = Answer.Defect;
		else
			choice = Answer.Cooperate;
		myLast = choice;
		return choice;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Detects having received the temptation payoff (we defected, the
	 * opponent cooperated) and starts the apology.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		if (myLast == Answer.Defect
				&& lastOpponentsAnswer == Answer.Cooperate)
			apologizeLeft = APOLOGY_ROUNDS;
	}

}
