# HardGoByMajority

The hard variant of GoByMajority: a sliding window instead of lifetime counts, and defection on ties.

- **Also known as:** —
- **Family:** tally
- **Source:** [`HardGoByMajorityPrisoner.java`](../../src/main/java/de/mhaller/pd/HardGoByMajorityPrisoner.java)

## How it works

Decides on the opponent’s most recent answers only (a window of three by default): it cooperates while the window says it is the net victim, defects otherwise — and on a tie it defects.

## Winning tactic

Recent behaviour counts, so it recovers quickly from early betrayals, unlike the lifetime-counting GoByMajority. The tie-breaks-to-defection rule makes it sharper against borderline opponents.

## When it's best

Against opponents with exploitable recent patterns; as the aggressive half of the majority family.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 1,975.6 months per matchup (rank 6 of 37)
- **Best opponent:** FirmButFair — only 1,000 months over 1,000 rounds
- **Worst opponent:** Upset — 5,001 months over 1,000 rounds


## Specialties

- Ties go to defection (GoByMajority: ties go to cooperation).

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
