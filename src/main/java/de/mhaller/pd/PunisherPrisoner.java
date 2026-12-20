// Experimental strategy, disabled since it never compiled cleanly: the
// referenced fields myScore/opponentScore do not exist, and the logic
// below the mode switch is unreachable. Kept for historical reference.
//
//package de.mhaller.pd;
//
//public class PunisherPrisoner extends AbstractPrisoner {
//
//	private Mode mode = Mode.Cooperator;
//
//	@Override
//	public Answer choice() {
//		if (getLastOpponentsAnswer() == Answer.Defect)
//			mode = Mode.Defector;
//
//		if (myScore > opponentScore)
//		{
//			mode = Mode.Cooperator;
//		}
//
//		return Answer.Cooperate;
//	}
//
//}