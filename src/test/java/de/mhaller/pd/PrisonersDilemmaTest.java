package de.mhaller.pd;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Tests for the game rules and basic strategy behaviour.
 *
 * @author Mike Haller
 */
public class PrisonersDilemmaTest {

	/**
	 * Verifies that an {@link AlwaysCooperatePrisoner} cooperates in every
	 * round, regardless of context.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testAlwaysCooperatePrisoners() throws Exception {
		Prisoner p = new AlwaysCooperatePrisoner();
		for (int i = 0; i < 10; i++) {
			assertEquals(Answer.Cooperate, p.choice());
		}
	}

	/**
	 * Verifies the new {@link SpitePrisoner} semantics: cooperative opening,
	 * defection while the opponent's recent answers are all defections,
	 * forgiveness as soon as a cooperation appears within the window, and
	 * the window sliding forwards.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testSpitePrisoner() throws Exception {
		Prisoner p = new SpitePrisoner();

		// Cooperative opening: no history yet.
		assertEquals(Answer.Cooperate, p.choice());

		// Opponent defects: Spite retaliates.
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Defect, p.choice());
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Defect, p.choice());

		// A cooperation inside the window earns forgiveness.
		p.tellOpponentsResult(Answer.Cooperate);
		assertEquals(Answer.Cooperate, p.choice());

		// The cooperation must not stay in the window forever: three more
		// defections push it out and Spite returns to defecting.
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Cooperate, p.choice());
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Cooperate, p.choice());
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Defect, p.choice());
	}

	/**
	 * Verifies that a {@link SpitePrisoner} with a window of one behaves
	 * like a pure last-move mirror with a cooperative opening.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testSpitePrisonerWindowOne() throws Exception {
		Prisoner p = new SpitePrisoner(1);

		assertEquals(Answer.Cooperate, p.choice());
		p.tellOpponentsResult(Answer.Cooperate);
		assertEquals(Answer.Cooperate, p.choice());
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Defect, p.choice());
		p.tellOpponentsResult(Answer.Cooperate);
		assertEquals(Answer.Cooperate, p.choice());
	}

	/**
	 * Verifies that a non-positive window is rejected.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test(expected = IllegalArgumentException.class)
	public void testSpitePrisonerInvalidWindow() throws Exception {
		new SpitePrisoner(0);
	}

	/**
	 * Verifies that a {@link PunisherPrisoner} cooperates until the opponent
	 * betrays it once, and defects for the rest of the game afterwards.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testPunisherPrisoner() throws Exception {
		Prisoner p = new PunisherPrisoner();

		// Cooperates as long as the opponent never betrays.
		assertEquals(Answer.Cooperate, p.choice());
		p.tellOpponentsResult(Answer.Cooperate);
		assertEquals(Answer.Cooperate, p.choice());

		// The opponent betrays: from now on this prisoner defects forever.
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Defect, p.choice());
		p.tellOpponentsResult(Answer.Cooperate);
		assertEquals(Answer.Defect, p.choice());
		p.tellOpponentsResult(Answer.Cooperate);
		assertEquals(Answer.Defect, p.choice());
	}

	/**
	 * Verifies the first rule with the cooperator in the first position:
	 * the silent one serves the full charge, the betrayer goes free.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testFirstRuleCooperator() throws Exception {
		Prisoner first = new AlwaysCooperatePrisoner();
		Prisoner second = new AlwaysDefectPrisoner();

		Game game = new Game(new Pair<Prisoner>(first, second));
		Round round = game.deal();

		// first stays silent, second rats out: the betrayer (second) goes free,
		// the silent one (first) gets the full charge (see Round.firstRule).
		assertEquals(Game.FULL_CHARGE, round.getSentence(first));
		assertEquals(Game.FREE, round.getSentence(second));
	}

	/**
	 * Verifies the first rule with the defector in the first position:
	 * the betrayer goes free, the silent one serves the full charge.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testFirstRuleDefector() throws Exception {
		Prisoner first = new AlwaysDefectPrisoner();
		Prisoner second = new AlwaysCooperatePrisoner();

		Game game = new Game(new Pair<Prisoner>(first, second));
		Round round = game.deal();

		// first rats out, second stays silent: the betrayer (first) goes free,
		// the silent one (second) gets the full charge.
		assertEquals(Game.FREE, round.getSentence(first));
		assertEquals(Game.FULL_CHARGE, round.getSentence(second));
	}

	/**
	 * Verifies the second rule: if both prisoners stay silent, both receive
	 * the minor charge of one month.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testSecondRule() throws Exception {
		Prisoner cooperator1 = new AlwaysCooperatePrisoner();
		Prisoner cooperator2 = new AlwaysCooperatePrisoner();

		Game game = new Game(new Pair<Prisoner>(cooperator1, cooperator2));
		Round round = game.deal();

		assertEquals(Game.MINOR_CHARGE, round.getSentence(cooperator1));
		assertEquals(Game.MINOR_CHARGE, round.getSentence(cooperator2));
	}

	/**
	 * Verifies the third rule: if both prisoners rat each other out, both
	 * receive the three-month sentence.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testThirdRule() throws Exception {
		Prisoner defector1 = new AlwaysDefectPrisoner();
		Prisoner defector2 = new AlwaysDefectPrisoner();

		Game game = new Game(new Pair<Prisoner>(defector1, defector2));
		Round round = game.deal();

		assertEquals(Game.THREE_MONTH_SENTENCE, round.getSentence(defector1));
		assertEquals(Game.THREE_MONTH_SENTENCE, round.getSentence(defector2));
	}

}