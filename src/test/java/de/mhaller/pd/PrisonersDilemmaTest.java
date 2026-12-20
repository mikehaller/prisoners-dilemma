package de.mhaller.pd;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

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
	 * Verifies that a {@link TwoTitsForTatPrisoner} forgives a single
	 * defection but retaliates against two in a row.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testTwoTitsForTatPrisoner() throws Exception {
		Prisoner p = new TwoTitsForTatPrisoner();

		assertEquals(Answer.Cooperate, p.choice());

		// One defection is forgiven:
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Cooperate, p.choice());

		// Two in a row are not:
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Defect, p.choice());

		// But a cooperation resets the counter:
		p.tellOpponentsResult(Answer.Cooperate);
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Cooperate, p.choice());
	}

	/**
	 * Verifies that a {@link TasakiPrisoner} plays tit-for-tat against a
	 * mostly-cooperative opponent and condemns a mostly-defecting one.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testTasakiPrisoner() throws Exception {
		// Against a cooperator: never condemned.
		Prisoner nice = new TasakiPrisoner();
		Prisoner opponent = new AlwaysCooperatePrisoner();
		Game game = new Game(new Pair<Prisoner>(nice, opponent));
		for (int i = 0; i < 2 * TasakiPrisoner.OBSERVATION_ROUNDS; i++)
			game.deal();
		assertEquals(Answer.Cooperate, nice.choice());

		// Against a defector: condemned after the observation phase.
		Prisoner nasty = new TasakiPrisoner();
		Game game2 = new Game(new Pair<Prisoner>(nasty, new AlwaysDefectPrisoner()));
		for (int i = 0; i < TasakiPrisoner.OBSERVATION_ROUNDS; i++)
			game2.deal();
		assertEquals(Answer.Defect, nasty.choice());
	}

	/**
	 * Verifies that a {@link HardGoByMajorityPrisoner} uses only the last
	 * five opponent moves and defects on ties.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testHardGoByMajorityPrisoner() throws Exception {
		Prisoner p = new HardGoByMajorityPrisoner();

		// Empty window: cooperates.
		assertEquals(Answer.Cooperate, p.choice());

		// 3 cooperations vs 2 defections in the window: cooperates.
		p.tellOpponentsResult(Answer.Cooperate);
		p.tellOpponentsResult(Answer.Cooperate);
		p.tellOpponentsResult(Answer.Cooperate);
		p.tellOpponentsResult(Answer.Defect);
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Cooperate, p.choice());

		// Another defection pushes the oldest cooperation out of the
		// window: now 2 vs 3, so it defects.
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Defect, p.choice());
	}

	/**
	 * Verifies that a {@link HardGoByMajorityPrisoner} defects on ties
	 * (the "hard" part): with an even window, 50/50 goes to defection.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testHardGoByMajorityPrisonerTie() throws Exception {
		Prisoner p = new HardGoByMajorityPrisoner(2);

		p.tellOpponentsResult(Answer.Cooperate);
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Defect, p.choice());
	}

	/**
	 * Verifies that a {@link UpsetPrisoner} answers the opposite of the
	 * opponent's last move, starting with a cooperation.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testUpsetPrisoner() throws Exception {
		Prisoner p = new UpsetPrisoner();

		assertEquals(Answer.Cooperate, p.choice());
		p.tellOpponentsResult(Answer.Cooperate);
		assertEquals(Answer.Defect, p.choice());
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Cooperate, p.choice());
	}

	/**
	 * Verifies that a {@link LimitedGrudgePrisoner} serves a fixed grudge
	 * of defections after a betrayal and cooperates again afterwards.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testLimitedGrudgePrisoner() throws Exception {
		Prisoner p = new LimitedGrudgePrisoner(2);

		assertEquals(Answer.Cooperate, p.choice());

		// Betrayal: two rounds of grudge, then forgiveness.
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Defect, p.choice());
		p.tellOpponentsResult(Answer.Cooperate);
		assertEquals(Answer.Defect, p.choice());
		p.tellOpponentsResult(Answer.Cooperate);
		assertEquals(Answer.Cooperate, p.choice());
	}

	/**
	 * Verifies the statistical behaviour of a {@link JossPrisoner}:
	 * retaliation is certain, but the unprovoked defection rate is close
	 * to {@link JossPrisoner#DEFECTION_PROBABILITY}.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testJossPrisoner() throws Exception {
		Prisoner p = new JossPrisoner();

		// Retaliation against defection is certain.
		p.tellOpponentsResult(Answer.Defect);
		for (int i = 0; i < 100; i++)
			assertEquals(Answer.Defect, p.choice());

		// After cooperation, roughly 10% of the answers are defections.
		p.tellOpponentsResult(Answer.Cooperate);
		int defections = 0;
		int rounds = 10000;
		for (int i = 0; i < rounds; i++) {
			if (p.choice() == Answer.Defect)
				defections++;
			p.tellOpponentsResult(Answer.Cooperate);
		}
		assertTrue("unprovoked defection rate too low: " + defections,
				defections > rounds * 0.05);
		assertTrue("unprovoked defection rate too high: " + defections,
				defections < rounds * 0.15);
	}

	/**
	 * Verifies that a {@link RtftPrisoner} plays tit-for-tat on odd rounds.
	 * (Even rounds are random and not asserted.)
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testRtftPrisoner() throws Exception {
		Prisoner p = new RtftPrisoner();

		// Round 1 (odd): cooperative opening.
		assertEquals(Answer.Cooperate, p.choice());
		p.tellOpponentsResult(Answer.Defect);

		// Round 2 (even): random, skipped.
		p.choice();
		p.tellOpponentsResult(Answer.Cooperate);

		// Round 3 (odd): mirrors the opponent's last answer (Cooperate).
		assertEquals(Answer.Cooperate, p.choice());
		p.tellOpponentsResult(Answer.Cooperate);

		// Round 4 (even): random, skipped.
		p.choice();
		p.tellOpponentsResult(Answer.Defect);

		// Round 5 (odd): mirrors (Defect).
		assertEquals(Answer.Defect, p.choice());
	}

	/**
	 * Verifies the statistical behaviour of a
	 * {@link GenerousTitForTatPrisoner}: certain retaliation is softened by
	 * an unearned cooperation rate close to the payoff-derived
	 * {@link GenerousTitForTatPrisoner#FORGIVENESS_PROBABILITY} (2/3).
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testGenerousTitForTatPrisoner() throws Exception {
		assertEquals(2.0 / 3.0,
				GenerousTitForTatPrisoner.FORGIVENESS_PROBABILITY, 1e-9);

		Prisoner p = new GenerousTitForTatPrisoner();

		p.tellOpponentsResult(Answer.Cooperate);
		for (int i = 0; i < 100; i++)
			assertEquals(Answer.Cooperate, p.choice());

		p.tellOpponentsResult(Answer.Defect);
		int cooperations = 0;
		int rounds = 10000;
		for (int i = 0; i < rounds; i++) {
			if (p.choice() == Answer.Cooperate)
				cooperations++;
			p.tellOpponentsResult(Answer.Defect);
		}
		assertTrue("unearned cooperation rate too low: " + cooperations,
				cooperations > rounds * 0.6);
		assertTrue("unearned cooperation rate too high: " + cooperations,
				cooperations < rounds * 0.73);
	}

	/**
	 * Verifies the gradual behaviour of a {@link GradualTitForTatPrisoner}:
	 * a single betrayal is answered with a one-round punishment string
	 * followed by two apology rounds; continued defection extends the
	 * string.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testGradualTitForTatPrisoner() throws Exception {
		Prisoner p = new GradualTitForTatPrisoner();

		// Round 1: cooperative opening.
		assertEquals(Answer.Cooperate, p.choice());

		// A single betrayal is answered with exactly one defection ...
		p.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Defect, p.choice());

		// ... followed by two apology rounds.
		p.tellOpponentsResult(Answer.Cooperate);
		assertEquals(Answer.Cooperate, p.choice());
		p.tellOpponentsResult(Answer.Cooperate);
		assertEquals(Answer.Cooperate, p.choice());

		// Continued defection grows the string: after two consecutive
		// betrayals the punishment lasts two rounds.
		Prisoner q = new GradualTitForTatPrisoner();
		q.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Defect, q.choice()); // string starts (length 1)
		q.tellOpponentsResult(Answer.Defect);
		assertEquals(Answer.Defect, q.choice()); // extended to length 2
		q.tellOpponentsResult(Answer.Cooperate);
		assertEquals(Answer.Cooperate, q.choice()); // apology 1
		q.tellOpponentsResult(Answer.Cooperate);
		assertEquals(Answer.Cooperate, q.choice()); // apology 2
	}

	/**
	 * Verifies the statistical behaviour of a
	 * {@link ProbabilityCooperatorPrisoner} and the validation of its
	 * probability.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test
	public void testProbabilityCooperatorPrisoner() throws Exception {
		Prisoner p = new ProbabilityCooperatorPrisoner(0.75);

		int cooperations = 0;
		int rounds = 10000;
		for (int i = 0; i < rounds; i++) {
			if (p.choice() == Answer.Cooperate)
				cooperations++;
		}
		assertTrue("cooperation rate too low: " + cooperations,
				cooperations > rounds * 0.72);
		assertTrue("cooperation rate too high: " + cooperations,
				cooperations < rounds * 0.78);
	}

	/**
	 * Verifies that an out-of-range probability is rejected.
	 *
	 * @throws Exception
	 *             unexpected
	 */
	@Test(expected = IllegalArgumentException.class)
	public void testProbabilityCooperatorInvalid() throws Exception {
		new ProbabilityCooperatorPrisoner(1.5);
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