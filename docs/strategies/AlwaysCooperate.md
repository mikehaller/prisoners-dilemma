# AlwaysCooperate

Stays silent in every round, no matter what the opponent does.

- **Also known as:** AllC
- **Family:** unconditional
- **Source:** [`AlwaysCooperatePrisoner.java`](../../src/main/java/de/mhaller/pd/AlwaysCooperatePrisoner.java)

## How it works

Plays Cooperate from the first round to the last. It never retaliates, never forgives (there is nothing to forgive) and never adapts.

## Winning tactic

It has no winning tactic of its own — it is the pure-cooperation baseline. Its role in a field of strategies is to be exploited: every defector in the tournament feeds on it.

## When it's best

Only when all opponents are equally nice, or in a fully cooperative group where mutual cooperation is guaranteed.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 4,232.8 months per matchup (rank 32 of 37)
- **Best opponent:** SoftGrudger — only 1,000 months over 1,000 rounds
- **Worst opponent:** AlwaysDefect — 12,000 months over 1,000 rounds


## Specialties

- The most exploited strategy in the game: against AlwaysDefect it serves the full 12-month charge every round (12,000 months over 1,000 rounds).
- Its presence in the field is what keeps "nice" strategies viable: exploiters need suckers, and AllC is the ultimate sucker.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
