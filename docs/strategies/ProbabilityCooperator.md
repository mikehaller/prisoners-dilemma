# ProbabilityCooperator

Cooperates with a fixed probability p in every round, independently of the opponent.

- **Also known as:** Cp
- **Family:** unpredictable
- **Source:** [`ProbabilityCooperatorPrisoner.java`](../../src/main/java/de/mhaller/pd/ProbabilityCooperatorPrisoner.java)

## How it works

Flips a biased coin before every round: Cooperate with probability p (default 0.5), Defect otherwise. RandomPrisoner is the special case p = 0.5.

## Winning tactic

A dial between AlwaysCooperate and AlwaysDefect: values near one behave like AllC, values near zero like AllD, intermediate values mix cooperation with unpredictability.

## When it's best

As a configurable wildcard; p near 1 in cooperative fields, p near 0 against exploiters.

## Benchmark performance

This strategy is deliberately **not part of the benchmark**: its
default configuration (p = 0.5) would merely duplicate RandomPrisoner.
Configure it with a constructor argument for a different p to give it a
distinct role.


## Specialties

- Not part of the benchmark: its default (p = 0.5) would merely duplicate RandomPrisoner.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
