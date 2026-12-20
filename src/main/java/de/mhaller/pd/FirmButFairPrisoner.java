package de.mhaller.pd;

/**
 * Firm But Fair (FBF): cooperates on the first move and cooperates in
 * every round except after having received the sucker payoff — i.e. it
 * defects only in the round after it cooperated while the opponent
 * defected.
 *
 * <p>
 * In memory-one notation this is S(1, 0, 1, 1): cooperate after (C,C),
 * defect after (C,D), cooperate after (D,C) and — the "fair" part — also
 * cooperate after (D,D). The strategy is firm about exploitation (it
 * always retaliates against being suckered) but fair (it never defects
 * first and does not escalate out of mutual defection).
 * </p>
 *
 * <p>
 * Note the known weakness of this literal definition: against a
 * permanent defector it alternates C, D, C, D and is exploited — it
 * always returns to cooperation after mutual defection.
 * </p>
 *
 * @author Mike Haller
 */
public class FirmButFairPrisoner extends AbstractPrisoner {

	private Answer myLast = Answer.None;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Cooperates, unless it was the sucker in the last round (played
	 * Cooperate against the opponent's Defect), in which case it defects
	 * exactly once.
	 * </p>
	 */
	@Override
	public Answer choice() {
		Answer last = getLastOpponentsAnswer();
		Answer choice;
		if (last == Answer.None)
			choice = Answer.Cooperate;
		else if (myLast == Answer.Cooperate
				&& last == Answer.Defect)
			choice = Answer.Defect;
		else
			choice = Answer.Cooperate;
		myLast = choice;
		return choice;
	}

}
