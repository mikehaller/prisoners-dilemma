package de.mhaller.pd;

/**
 * The anti-mirror ("Upset") strategy: it does the opposite of the
 * opponent's last move. Known as Reverse Tit for Tat (RTFT) in the
 * strategy catalogs of the literature; do not confuse the acronym with
 * {@link RtftPrisoner} (Randomized Tit-for-Tat).
 *
 * <p>
 * It cooperates in the first round and afterwards always answers
 * {@link Answer#Defect} to the opponent's cooperation and
 * {@link Answer#Cooperate} to the opponent's defection — the classic
 * oddball entrant that punishes exploitation by rewarding it.
 * </p>
 *
 * @author Mike Haller
 */
public class UpsetPrisoner extends AbstractPrisoner {

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Cooperates in the first round, then returns the opposite of the
	 * opponent's last answer.
	 * </p>
	 */
	@Override
	public Answer choice() {
		Answer last = getLastOpponentsAnswer();
		if (last == Answer.None)
			return Answer.Cooperate;
		return last == Answer.Cooperate ? Answer.Defect : Answer.Cooperate;
	}

}
