# Spite

Cooperates while the opponent has cooperated anywhere in its recent window.

- **Also known as:** —
- **Family:** reactive
- **Source:** [`SpitePrisoner.java`](../../src/main/java/de/mhaller/pd/SpitePrisoner.java)

## How it works

Opens cooperatively. Afterwards it cooperates if the opponent cooperated at least once within a sliding window of the last three moves; it defects only if the opponent has been silent (defecting) throughout the window.

## Winning tactic

A forgiving window instead of a strict mirror: a single cooperative gesture by the opponent is enough to earn cooperation again, which keeps the relationship alive through occasional betrayals.

## When it's best

Against opponents that cooperate intermittently, and against strategies that probe and then behave.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,339.2 months per matchup (rank 15 of 37)
- **Best opponent:** Tasaki — only 1,000 months over 1,000 rounds
- **Worst opponent:** PerKind — 8,327 months over 1,000 rounds


## Specialties

- The strict-polarity cousin of HardTitForTat: Spite cooperates while any recent move was cooperation; HTFT cooperates only while no recent move was defection.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
