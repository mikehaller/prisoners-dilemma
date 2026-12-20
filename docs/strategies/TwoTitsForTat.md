# TwoTitsForTat

Retaliates only after the opponent has defected twice in a row.

- **Also known as:** TFTT, Tit for Two Tats
- **Family:** reactive
- **Source:** [`TwoTitsForTatPrisoner.java`](../../src/main/java/de/mhaller/pd/TwoTitsForTatPrisoner.java)

## How it works

Like TitForTat, but a single defection by the opponent is ignored; only two consecutive defections trigger retaliation.

## Winning tactic

Tolerance: it absorbs one-off betrayals (and noise) without escalating, which keeps cooperative relationships stable.

## When it's best

In noisy games, and against opponents that defect occasionally but not persistently.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,201.7 months per matchup (rank 12 of 37)
- **Best opponent:** Spite — only 1,000 months over 1,000 rounds
- **Worst opponent:** PerKind — 8,004 months over 1,000 rounds


## Specialties

- Naming trap: the SEP table also lists TTFT ("Two Tits for Tat") as the strategy that doubles its retaliation — that is Ttft in this repository. This class implements the tolerant TFTT.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
