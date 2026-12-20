# AlwaysDefect

Betrays in every round, no matter what the opponent does.

- **Also known as:** AllD
- **Family:** unconditional
- **Source:** [`AlwaysDefectPrisoner.java`](../../src/main/java/de/mhaller/pd/AlwaysDefectPrisoner.java)

## How it works

Plays Defect from the first round to the last. It can never be suckered, but it also never earns the reward of mutual cooperation.

## Winning tactic

Exploits every cooperator in the field to the maximum (temptation payoff every round) while remaining unexploitable itself. Against other defectors it earns only the punishment payoff.

## When it's best

When the field is full of cooperative or forgiving strategies and nothing retaliates effectively.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,423.1 months per matchup (rank 17 of 37)
- **Best opponent:** Upset — only 0 months over 1,000 rounds
- **Worst opponent:** HardMajority — 3,000 months over 1,000 rounds


## Specialties

- The risk-averse baseline of the game.
- Ranked only mid-field here (17th) because mutual defection is a mediocre outcome and effective retaliators (Punisher, Tasaki, HardMajority) keep it in check.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
