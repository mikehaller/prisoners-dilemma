# Random

Cooperates and defects with equal probability, independently every round.

- **Also known as:** RAND
- **Family:** unpredictable
- **Source:** [`RandomPrisoner.java`](../../src/main/java/de/mhaller/pd/RandomPrisoner.java)

## How it works

Flips an (ideally seeded) coin before every round. It remembers nothing and reacts to nothing.

## Winning tactic

Pure unpredictability: exploiters that need a pattern to attack (mirrors, majority voters) cannot lock onto it. It also keeps cooperation alive against forgiving opponents by defecting rarely and unpredictably.

## When it's best

Against deterministic exploiters that require a readable history; as a sealed wildcard entry.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 4,711.8 months per matchup (rank 35 of 37)
- **Best opponent:** AlwaysCooperate — only 509 months over 1,000 rounds
- **Worst opponent:** AlwaysDefect — 7,581 months over 1,000 rounds


## Specialties

- The special case p = 0.5 of ProbabilityCooperator.
- Non-deterministic by default; set -Dpd.seed to make it (and the benchmark) reproducible.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
