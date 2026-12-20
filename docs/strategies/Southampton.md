# Southampton

The Southampton group strategy: handshake, then master/slave roles.

- **Also known as:** SGS
- **Family:** group
- **Source:** [`SouthamptonPrisoner.java`](../../src/main/java/de/mhaller/pd/SouthamptonPrisoner.java)

## How it works

Two SGS players recognise each other through a predetermined handshake sequence (C, D, C, D, D by default). Once recognised, they take the roles of master and slave: the master defects always, the slave cooperates always, so the master wins the maximum payoff. Opponents that do not play the handshake are answered with defection.

## Winning tactic

Organised cooperation within the kin group, organised exploitation outside it: the handshake guarantees that exactly one SGS player profits maximally from every other kin encounter.

## When it's best

In the original Southampton tournaments, where handshakes and roles are assigned out of band.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,429.0 months per matchup (rank 18 of 37)
- **Best opponent:** AlwaysCooperate — only 2 months over 1,000 rounds
- **Worst opponent:** AlwaysDefect — 3,018 months over 1,000 rounds


## Specialties

- In this two-player simulation the master/slave role is configurable; the default no-arg constructor assigns a fixed role.
- An empty handshake configuration is rejected with an IllegalArgumentException.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
