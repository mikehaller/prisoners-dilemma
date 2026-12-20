# HardTitForTat

Cooperates only while the opponent has not defected recently.

- **Also known as:** HTFT
- **Family:** reactive
- **Source:** [`HardTitForTatPrisoner.java`](../../src/main/java/de/mhaller/pd/HardTitForTatPrisoner.java)

## How it works

Cooperates on the first move; afterwards it defects if the opponent defected on any of its previous three moves (window size), and cooperates otherwise.

## Winning tactic

Strict polarity: any recent aggression from the opponent is answered with defection, but a clean recent history immediately restores cooperation.

## When it's best

Against opponents with isolated betrayals followed by clean records.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 1,684.1 months per matchup (rank 4 of 37)
- **Best opponent:** AlwaysCooperate — only 1,000 months over 1,000 rounds
- **Worst opponent:** AlwaysDefect — 3,009 months over 1,000 rounds


## Specialties

- The strict-polarity cousin of Spite: Spite cooperates while any recent move was cooperation; HTFT cooperates only while none was defection.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
