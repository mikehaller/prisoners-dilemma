# Punisher

Cooperates until the opponent betrays it once — then defects for the rest of the game.

- **Also known as:** GRIM, Trigger
- **Family:** reactive
- **Source:** [`PunisherPrisoner.java`](../../src/main/java/de/mhaller/pd/PunisherPrisoner.java)

## How it works

Plays Cooperate as long as the opponent has never defected. The first defection by the opponent flips a permanent switch: from then on it defects in every remaining round, no matter what.

## Winning tactic

Maximal deterrence. The threat of a forever-ending relationship after a single betrayal is the strongest possible warning, and against rational or testing opponents it therefore earns near-mutual-cooperation scores.

## When it's best

Against opponents that test once and then behave, and against fields where the threat alone is enough.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 1,547.8 months per matchup (rank 1 of 37)
- **Best opponent:** Upset — only 16 months over 1,000 rounds
- **Worst opponent:** AlwaysDefect — 3,009 months over 1,000 rounds


## Specialties

- Fragile in noisy games: one accidental defection locks it into permanent retaliation forever (LimitedGrudge and SoftGrudger are the noise-tolerant variants).
- Ranked first in this field’s benchmark — deterrence works.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
