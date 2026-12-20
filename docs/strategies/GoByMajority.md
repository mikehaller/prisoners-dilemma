# GoByMajority

Cooperates when it has been exploited more often than it has exploited; defects otherwise.

- **Also known as:** Soft Majority (SM)
- **Family:** tally
- **Source:** [`GoByMajorityPrisoner.java`](../../src/main/java/de/mhaller/pd/GoByMajorityPrisoner.java)

## How it works

Keeps a lifetime count of the opponent’s answers. It cooperates if the number of the opponent’s defections exceeds the number of its cooperations (i.e. it is the net victim), and defects otherwise; ties go to cooperation.

## Winning tactic

A vote by tally: as long as the score sheet says the opponent has been the aggressor, GoByMajority keeps cooperating in the hope of restoring mutual cooperation; once it is the net aggressor, it switches to exploitation.

## When it's best

Against opponents whose aggression is outweighed by their cooperation over the long run.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,133.8 months per matchup (rank 10 of 37)
- **Best opponent:** Pavlov — only 1,000 months over 1,000 rounds
- **Worst opponent:** HardMajority — 6,000 months over 1,000 rounds


## Specialties

- Lifetime counts make it slow to recover from early betrayals — HardGoByMajority is the windowed, faster variant.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
