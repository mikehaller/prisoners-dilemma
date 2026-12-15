package de.mhaller.pd;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class PrisonersDilemmaTest {

	@Test
	public void testAlwaysCooperatePrisoners() throws Exception {
		Prisoner p = new AlwaysCooperatePrisoner();
		for (int i = 0; i < 10; i++) {
			assertEquals(Answer.Cooperate, p.choice());
		}
	}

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

	@Test
	public void testSecondRule() throws Exception {
		Prisoner cooperator1 = new AlwaysCooperatePrisoner();
		Prisoner cooperator2 = new AlwaysCooperatePrisoner();

		Game game = new Game(new Pair<Prisoner>(cooperator1, cooperator2));
		Round round = game.deal();

		assertEquals(Game.MINOR_CHARGE, round.getSentence(cooperator1));
		assertEquals(Game.MINOR_CHARGE, round.getSentence(cooperator2));
	}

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
