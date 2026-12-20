package de.mhaller.pd;

/**
 * Soft Grudger (SGRIM): like {@link PunisherPrisoner} (GRIM), but the
 * betrayal is not answered with permanent defection: the opponent is
 * punished with the fixed pattern D, D, D, D, C, C — four retaliating
 * defections followed by two cooling-off cooperations — after which this
 * prisoner resumes tit-for-tat behaviour.
 *
 * <p>
 * A further betrayal starts the pattern again.
 * </p>
 *
 * @author Mike Haller
 */
public class SoftGrudgerPrisoner extends AbstractPrisoner {

	/** Retaliating defections of the punishment pattern. */
	public static final int PUNISH_ROUNDS = 4;

	/** Cooling-off cooperations of the punishment pattern. */
	public static final int APOLOGY_ROUNDS = 2;

	private boolean punishing;

	private int punishLeft;

	private int apologizeLeft;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Plays tit-for-tat until the opponent defects, then serves
	 * {@link #PUNISH_ROUNDS} defections followed by
	 * {@link #APOLOGY_ROUNDS} cooperations, then tit-for-tat again.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (apologizeLeft > 0) {
			apologizeLeft--;
			return Answer.Cooperate;
		}
		if (punishing) {
			if (punishLeft > 0) {
				punishLeft--;
				if (punishLeft == 0)
					apologizeLeft = APOLOGY_ROUNDS;
				return Answer.Defect;
			}
			punishing = false;
		}
		Answer last = getLastOpponentsAnswer();
		if (last == Answer.Defect) {
			punishing = true;
			punishLeft = PUNISH_ROUNDS - 1;
			return Answer.Defect;
		}
		return Answer.Cooperate;
	}

}
