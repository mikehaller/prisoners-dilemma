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
