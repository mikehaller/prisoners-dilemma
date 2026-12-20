# LimitedGrudge

Tit for Tat with a time-limited grudge.

- **Also known as:** —
- **Family:** reactive
- **Source:** [`LimitedGrudgePrisoner.java`](../../src/main/java/de/mhaller/pd/LimitedGrudgePrisoner.java)

## How it works

Plays TitForTat, but whenever the opponent defects it holds a grudge and defects for the next few rounds (three by default) before being willing to cooperate again.

## Winning tactic

A middle ground between permanent punishment (Punisher) and immediate forgiveness (Spite): betrayal has a bounded, predictable cost, and the relationship recovers on a known schedule.

## When it's best

Against fields where permanent retaliation is too fragile but pure mirroring is too soft.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 1,684.1 months per matchup (rank 5 of 37)
- **Best opponent:** Spite — only 1,000 months over 1,000 rounds
- **Worst opponent:** AlwaysDefect — 3,009 months over 1,000 rounds


## Specialties

- The bridge between Punisher (never forgives) and Spite (forgives within a window).

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
