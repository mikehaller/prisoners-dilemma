# Upset

Does the opposite of the opponent’s last move.

- **Also known as:** Reverse Tit for Tat (RTFT)
- **Family:** oddball
- **Source:** [`UpsetPrisoner.java`](../../src/main/java/de/mhaller/pd/UpsetPrisoner.java)

## How it works

Cooperates in the first round; afterwards it answers every cooperation with a defection and every defection with a cooperation.

## Winning tactic

The classic oddball: exploiters that mirror get their exploitation rewarded, because Upset converts every defection into cooperation and every cooperation into defection. It punishes greed by feeding on it.

## When it's best

Against mirror strategies and other pattern-bound exploiters.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 6,165.4 months per matchup (rank 37 of 37)
- **Best opponent:** AlwaysCooperate — only 1 months over 1,000 rounds
- **Worst opponent:** AlwaysDefect — 12,000 months over 1,000 rounds


## Specialties

- Reverse Tit for Tat in strategy catalogs — do not confuse the acronym RTFT with Rtft (Randomized Tit-for-Tat).
- Helpless against unconditional defectors, which it rewards forever (its worst matchup).

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
