# AdaptiveTitForTat

Estimates how cooperative the opponent is and plays accordingly.

- **Also known as:** ATFT
- **Family:** adaptive
- **Source:** [`AdaptiveTitForTatPrisoner.java`](../../src/main/java/de/mhaller/pd/AdaptiveTitForTatPrisoner.java)

## How it works

Tracks a continuous variable "world" in [0, 1]: after every answer of the opponent it moves world towards 1 (cooperation observed) or towards 0 (defection observed) with a fixed adaptation rate. Its own move follows the estimate.

## Winning tactic

Soft discrimination: instead of a binary verdict (Tasaki) or a hard trigger (Punisher), ATFT continuously weighs evidence, so it can cooperate with semi-cooperative opponents and tighten progressively as trust erodes.

## When it's best

Against fields with mixed opponent types, where gradual discrimination beats all-or-nothing rules.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,099.6 months per matchup (rank 9 of 37)
- **Best opponent:** APavlov — only 1,000 months over 1,000 rounds
- **Worst opponent:** Mistrust — 6,000 months over 1,000 rounds


## Specialties

- The adaptation rate controls how fast trust changes.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
