package de.mhaller.pd;

/**
 * A "win-stay, lose-shift" prisoner (also known as Pavlov or
 * Tit-for-Tat-Tits-for-Tats).
 *
 * <p>
 * Cooperates on the first round. Afterwards it repeats its own last move
 * if that move matched the opponent's last move (the round "went well")
 * and switches its move otherwise (the round "went badly").
 * </p>
 *
 * @author Mike Haller
 */
public class PavlovPrisoner extends AbstractPrisoner {

	private Answer myLastAnswer;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Computes the next answer via {@link #calcAnswer()} and remembers it
	 * as this prisoner's own last answer.
	 * </p>
	 */
	@Override
	public Answer choice() {
		Answer answer = calcAnswer();
		myLastAnswer = answer;
		return answer;
	}

	/**
	 * Computes the next answer from the opponent's last answer and this
	 * prisoner's own last answer.
	 *
	 * @return {@link Answer#Cooperate} if no round was played yet or if the
	 *         own last answer matched the opponent's, {@link Answer#Defect}
	 *         if it did not match
	 * @throws IllegalStateException
	 *             if the state combination is unexpected (unreachable)
	 */
	protected Answer calcAnswer() {
		if (getLastOpponentsAnswer() == Answer.None) {
			return Answer.Cooperate;
		}
		if (getLastOpponentsAnswer() != myLastAnswer) {
			return Answer.Defect;
		}
		if (getLastOpponentsAnswer() == myLastAnswer) {
			return Answer.Cooperate;
		}
		throw new IllegalStateException();
	}

}
