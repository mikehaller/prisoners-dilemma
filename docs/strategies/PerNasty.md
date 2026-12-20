# PerNasty

The mirror image of PerKind: a fixed period of three, (C, C, D).

- **Also known as:** —
- **Family:** periodic
- **Source:** [`PerNastyPrisoner.java`](../../src/main/java/de/mhaller/pd/PerNastyPrisoner.java)

## How it works

Emits Cooperate, Cooperate, Defect, then repeats the cycle forever, regardless of the opponent.

## Winning tactic

Also a metronome — but its two cooperative beats per cycle make it look nicer to forgiving opponents than PerKind.

## When it's best

Only as a wildcard; like all periodic strategies it is exploitable by adaptive ones.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 5,457.4 months per matchup (rank 36 of 37)
- **Best opponent:** Spite — only 667 months over 1,000 rounds
- **Worst opponent:** AlwaysDefect — 9,003 months over 1,000 rounds


## Specialties

- Its periodic cooperation is what periodic-strategy hunters (e.g. APavlov’s Months-type rule) look for.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
