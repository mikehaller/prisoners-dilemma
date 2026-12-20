package de.mhaller.pd;

/**
 * A prisoner that plays tit-for-tat but starts with a defection — the
 * Suspicious Tit for Tat (STFT) of the strategy catalogs — i.e. it
 * distrusts the opponent from the very first round and mirrors its moves
 * afterwards.
 *
 * @author Mike Haller
 */
public class MistrustPrisoner extends AbstractPrisoner {

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Defects if no round has been played yet, otherwise copies the
	 * opponent's last answer.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (getLastOpponentsAnswer() == Answer.None)
			return Answer.Defect;
		return getLastOpponentsAnswer();
	}

}
