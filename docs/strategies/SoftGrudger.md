# SoftGrudger

GRIM with a time limit: punishment ends after a few rounds, followed by an apology.

- **Also known as:** SGRIM
- **Family:** reactive
- **Source:** [`SoftGrudgerPrisoner.java`](../../src/main/java/de/mhaller/pd/SoftGrudgerPrisoner.java)

## How it works

Like Punisher (GRIM) it punishes betrayal — but the punishment lasts only a fixed number of rounds (four by default), after which it apologises with cooperation for a couple of rounds (two by default) before resuming normal play.

## Winning tactic

Bounded deterrence: the threat of punishment is real but survivable, and the apology gives the opponent an explicit path back to cooperation.

## When it's best

In noisy games where permanent triggers (Punisher) are too fragile.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,283.1 months per matchup (rank 13 of 37)
- **Best opponent:** HardTitForTat — only 1,000 months over 1,000 rounds
- **Worst opponent:** AlwaysDefect — 5,997 months over 1,000 rounds


## Specialties

- SGRIM = Soft GRIM: the noise-tolerant member of the GRIM family.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
