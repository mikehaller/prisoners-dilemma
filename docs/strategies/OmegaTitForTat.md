# OmegaTitForTat

Tit for Tat with randomness detection and deadlock recovery; second place in the 2005 Axelrod reprise.

- **Also known as:** OTFT, ΩTFT
- **Family:** adaptive
- **Source:** [`OmegaTitForTatPrisoner.java`](../../src/main/java/de/mhaller/pd/OmegaTitForTatPrisoner.java)

## How it works

Plays TitForTat after a cooperative opening while tracking two properties of the opponent: a randomness counter (every change of the opponent’s move increases it) and a deadlock state. When the opponent looks random, OTFT switches to an unpredictable mode; when the game deadlocks in mutual defection, it tries to break the deadlock.

## Winning tactic

TFT’s clarity plus escape hatches: it keeps the cooperative core but refuses to be locked into a spiral or exploited by unpredictability.

## When it's best

Against noisy or randomising opponents; as a robust generalist.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,328.3 months per matchup (rank 14 of 37)
- **Best opponent:** Upset — only 256 months over 1,000 rounds
- **Worst opponent:** AlwaysDefect — 7,500 months over 1,000 rounds


## Specialties

- Finished second in the 2005 reprise tournament behind APavlov.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
