# APavlov

The highest scoring strategy of the 2005 Axelrod reprise tournament.

- **Also known as:** —
- **Family:** adaptive
- **Source:** [`APavlovPrisoner.java`](../../src/main/java/de/mhaller/pd/APavlovPrisoner.java)

## How it works

Plays TitForTat for the first six rounds, then identifies the opponent from its last six moves: no defection ⇒ cooperative (keep playing TFT); many defections ⇒ AllD type (defect always); other patterns ⇒ respond with the matching rule (e.g. mirror STFT, exploit Months-type oscillators).

## Winning tactic

Identify then optimise: it spends a short observation phase to classify the opponent into a known type and then plays the best-response rule for that type — cooperation with the nice, exploitation with the exploitable.

## When it's best

Against heterogeneous fields (the setting of the 2005 tournament it was built for).

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 1,552.2 months per matchup (rank 2 of 37)
- **Best opponent:** Adaptive — only 30 months over 1,000 rounds
- **Worst opponent:** Prober — 3,018 months over 1,000 rounds


## Specialties

- Winner of the 2005 reprise of Axelrod’s tournament; ranked second in this field’s benchmark.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
