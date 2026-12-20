# Fortress3

Kin recognition by the sequence (D, D, C), with probing against non-kin.

- **Also known as:** —
- **Family:** group
- **Source:** [`Fortress3Prisoner.java`](../../src/main/java/de/mhaller/pd/Fortress3Prisoner.java)

## How it works

Recognises kin by the sequence D, D, C. Against recognised kin it cooperates until the opponent defects, then defects for the rest of the game. Against non-kin it defects, but whenever the opponent has defected twice in a row it offers one cooperation — to test whether the opponent is actually attacking or merely noisy — before resuming its defections.

## Winning tactic

A fortress with a gate: kin in, strangers out, and a single cooperative probe to tell apart genuine attackers from noisy ones.

## When it's best

In tournaments with many group strategies, where kin detection decides who gets the cooperative surplus.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 4,622.4 months per matchup (rank 34 of 37)
- **Best opponent:** AlwaysCooperate — only 1 months over 1,000 rounds
- **Worst opponent:** HardMajority — 7,500 months over 1,000 rounds


## Specialties

- The probing cooperation is what separates it from pure AlwaysDefect-against-strangers.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
