# FirmButFair

Retaliates against being suckered, but never escalates otherwise.

- **Also known as:** FBF, S(1,0,1,1)
- **Family:** reactive
- **Source:** [`FirmButFairPrisoner.java`](../../src/main/java/de/mhaller/pd/FirmButFairPrisoner.java)

## How it works

Cooperates on the first move and in every round except the one after it was suckered (cooperated while the opponent defected). In memory-one notation S(1, 0, 1, 1): it never defects first and never defects out of mutual defection.

## Winning tactic

Exactly one round of retaliation per betrayal, then fairness again: firm enough to make sucker-play unprofitable, fair enough to keep mutual cooperation stable.

## When it's best

Against exploitative opponents in mostly-cooperative fields.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 3,168.0 months per matchup (rank 26 of 37)
- **Best opponent:** APavlov — only 1,000 months over 1,000 rounds
- **Worst opponent:** AlwaysDefect — 7,500 months over 1,000 rounds


## Specialties

- One of the classic "generous-ish" memory-one strategies; its fairness is also why persistent defectors can settle into mutual defection with it.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
