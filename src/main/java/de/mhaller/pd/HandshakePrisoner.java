package de.mhaller.pd;

/**
 * Handshake: a group strategy from the Southampton tournaments. It
 * opens with the recognizable sequence D, C. If the opponent behaves
 * the same way (i.e. its first two moves were D and C), it is
 * recognized as kin and this prisoner cooperates from then on; against
 * anyone else it defects from then on.
 *
 * <p>
 * Group strategies are normally only meaningful in multi-player
 * tournaments where recognition protects cooperation among friends; in
 * this two-player simulation they serve as simple kin-detection
 * showcases.
 * </p>
 *
 * @author Mike Haller
 */
public class HandshakePrisoner extends AbstractPrisoner {

	private static final Answer[] HANDSHAKE = { Answer.Defect,
			Answer.Cooperate };

	private int round;

	private boolean kin;

	private boolean mismatched;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Plays the handshake sequence D, C; afterwards cooperates forever
	 * against recognized kin and defects forever otherwise.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (round < HANDSHAKE.length) {
			Answer answer = HANDSHAKE[round];
			round++;
			return answer;
		}
		return kin ? Answer.Cooperate : Answer.Defect;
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
		if (mismatched || round > HANDSHAKE.length)
			return;
		int index = round - 1;
		if (lastOpponentsAnswer != HANDSHAKE[index])
			mismatched = true;
		else if (round == HANDSHAKE.length)
			kin = true;
	}

}
