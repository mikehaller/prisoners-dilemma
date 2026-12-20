package de.mhaller.pd;

/**
 * Southampton Group Strategy (SGS): a representative of the family of
 * strategies designed for the Southampton IPD tournaments. Two SGS
 * players recognize each other through a predetermined handshake
 * sequence; once recognized, they take the role of master or slave: the
 * master defects always, the slave cooperates always, so that the
 * master wins the maximum points. An opponent that does not play the
 * handshake sequence is not recognized and is answered with defection
 * (to minimize its score).
 *
 * <p>
 * In the original tournaments the handshake sequence and the role
 * assignment are agreed upon out of band by the SGS group. This
 * two-player simulation therefore makes both configurable: the default
 * sequence is C, D, C, D, D and the default role is {@code master}.
 * During the handshake the prisoner plays the sequence itself; from the
 * round after a completed recognition on, the role behaviour applies.
 * </p>
 *
 * @author Mike Haller
 */
public class SouthamptonPrisoner extends AbstractPrisoner {

	/** Default handshake sequence of the SGS group. */
	public static final Answer[] DEFAULT_HANDSHAKE = { Answer.Cooperate,
			Answer.Defect, Answer.Cooperate, Answer.Defect,
			Answer.Defect };

	private final Answer[] handshake;

	private final boolean master;

	private int round;

	private boolean kin;

	private boolean mismatched;

	/**
	 * Creates a master with the {@link #DEFAULT_HANDSHAKE}.
	 */
	public SouthamptonPrisoner() {
		this(true, DEFAULT_HANDSHAKE);
	}

	/**
	 * @param master
	 *            {@code true} to play the defecting master role,
	 *            {@code false} for the cooperating slave role
	 * @param handshake
	 *            the recognition sequence; must not be empty
	 * @throws IllegalArgumentException
	 *             if the handshake is empty
	 */
	public SouthamptonPrisoner(boolean master, Answer[] handshake) {
		if (handshake == null || handshake.length == 0)
			throw new IllegalArgumentException("handshake must not be empty");
		this.master = master;
		this.handshake = handshake.clone();
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Plays the handshake sequence; afterwards takes the master or slave
	 * role against recognized kin and defects against everyone else.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (round < handshake.length) {
			Answer answer = handshake[round];
			round++;
			return answer;
		}
		if (!kin)
			return Answer.Defect;
		return master ? Answer.Defect : Answer.Cooperate;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Compares the opponent's opening moves with the handshake sequence.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		if (mismatched || round > handshake.length)
			return;
		int index = round - 1;
		if (lastOpponentsAnswer != handshake[index])
			mismatched = true;
		else if (round == handshake.length)
			kin = true;
	}

}
