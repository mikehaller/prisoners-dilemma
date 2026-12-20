package de.mhaller.pd;

/**
 * Convenient base class for {@link Prisoner} strategies.
 *
 * <p>
 * It records the opponent's last answer so that subclasses can implement
 * reactive strategies (TitForTat, Pavlov, ...) simply by consulting
 * {@link #getLastOpponentsAnswer()} inside {@link #choice()}.
 * </p>
 *
 * @author Mike Haller
 */
public abstract class AbstractPrisoner implements Prisoner {

	private Answer lastOpponentsAnswer = Answer.None;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation simply stores the answer; subclasses may
	 * override and extend the recording behaviour.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		this.lastOpponentsAnswer = lastOpponentsAnswer;
	}

	/**
	 * Returns the opponent's answer of the last round.
	 *
	 * @return the opponent's last answer, or {@link Answer#None} if no
	 *         round has been played yet
	 */
	public Answer getLastOpponentsAnswer() {
		return lastOpponentsAnswer;
	}

}
