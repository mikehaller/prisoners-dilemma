# Fortress4

Fortress3 with a longer handshake and a stricter probe.

- **Also known as:** —
- **Family:** group
- **Source:** [`Fortress4Prisoner.java`](../../src/main/java/de/mhaller/pd/Fortress4Prisoner.java)

## How it works

Like Fortress3, but kin are recognised by the sequence D, D, D, C, and non-kin are only probed with one cooperation after the opponent has defected three consecutive moves.

## Winning tactic

A stricter gate: the longer handshake admits fewer false kin, and the stricter probe wastes less cooperation on noisy strangers.

## When it's best

In fields with many group strategies and noisy opponents.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 3,849.7 months per matchup (rank 31 of 37)
- **Best opponent:** AlwaysCooperate — only 1 months over 1,000 rounds
- **Worst opponent:** HardMajority — 5,997 months over 1,000 rounds


## Specialties

- Pairs naturally with Fortress3 in the same tournament (kin recognition is pairwise).

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
