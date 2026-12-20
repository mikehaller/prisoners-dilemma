# Handshake

Recognises kin by a two-move handshake, then cooperates with kin and defects against everyone else.

- **Also known as:** —
- **Family:** group
- **Source:** [`HandshakePrisoner.java`](../../src/main/java/de/mhaller/pd/HandshakePrisoner.java)

## How it works

Opens with the recognisable sequence (D, C). If the opponent’s first two moves were the same, it is recognised as kin and this prisoner cooperates from then on; against anyone else it defects for the rest of the game.

## Winning tactic

Protection of in-group cooperation: kin always find each other and then cooperate unconditionally, while outsiders are denied cooperation entirely.

## When it's best

In multi-player tournaments where recognition protects cooperation among friends; in this two-player simulation it serves as a kin-detection showcase.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,375.3 months per matchup (rank 16 of 37)
- **Best opponent:** AlwaysCooperate — only 1 months over 1,000 rounds
- **Worst opponent:** HardMajority — 3,009 months over 1,000 rounds


## Specialties

- A mismatched handshake can never be undone by a coincidental later match (a deliberate design decision).

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
