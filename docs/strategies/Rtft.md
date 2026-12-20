# Rtft

Tit for Tat on odd rounds, a random answer on even rounds.

- **Also known as:** Randomized Tit-for-Tat
- **Family:** unpredictable
- **Source:** [`RtftPrisoner.java`](../../src/main/java/de/mhaller/pd/RtftPrisoner.java)

## How it works

Alternates between pure mirroring (TitForTat) and a random move, regardless of the opponent.

## Winning tactic

Unpredictability with a cooperative core: deterministic exploiters cannot tell which rounds will be random, so their patterns never fully pay off, while the TFT half still punishes real betrayals.

## When it's best

Against deterministic exploiters that need a fully readable history.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 3,696.1 months per matchup (rank 29 of 37)
- **Best opponent:** TwoTitsForTat — only 753 months over 1,000 rounds
- **Worst opponent:** Fortress4 — 5,378 months over 1,000 rounds


## Specialties

- Acronym warning: "RTFT" also stands for Reverse Tit for Tat in some catalogs — that is Upset in this repository, not this strategy.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
