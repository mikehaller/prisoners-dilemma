# PerKind

Plays its answers in a fixed period of three: (D, D, C).

- **Also known as:** —
- **Family:** periodic
- **Source:** [`PerKindPrisoner.java`](../../src/main/java/de/mhaller/pd/PerKindPrisoner.java)

## How it works

Emits Defect, Defect, Cooperate, then repeats the cycle forever, regardless of the opponent.

## Winning tactic

No tactic at all — it is a metronome. Its only "strategy" is that opponents with matching rhythm may accidentally synchronise with it.

## When it's best

Only as a wildcard; periodic strategies are generally exploitable by adaptive ones.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 4,546.0 months per matchup (rank 33 of 37)
- **Best opponent:** AlwaysCooperate — only 333 months over 1,000 rounds
- **Worst opponent:** HardMajority — 5,997 months over 1,000 rounds


## Specialties

- The mirror image is PerNasty, which plays (C, C, D).

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
