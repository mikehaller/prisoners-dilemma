# The Payoff Matrix

This document describes the payoff matrix of this repository's
Prisoner's Dilemma — the numbers that decide how many months each
prisoner serves per round, and how they relate to the standard
game-theory notation used in the literature.

## The Story Behind the Numbers

Two suspects are held in separate rooms and each chooses between two
answers:

- **Cooperate** — stay silent and assist your partner.
- **Defect** — rat out your partner and testify against them.

The prosecutor's rules (implemented in
[`Round.calculateSentences()`](../../src/main/java/de/mhaller/pd/Round.java))
are:

1. **Both stay silent.** The evidence is weak, so both receive only a
   minor charge: **1 month** each.
2. **Both rat.** Both confessions are accepted, but neither gets full
   credit: **3 months** each.
3. **One rats, one stays silent.** The betrayer walks **free (0
   months)**; the silent partner receives the **full one-year charge
   (12 months)**.

## The Sentence Matrix

Read each cell as the sentence (in months of jail time) the *row
player* serves, given their choice and the opponent's choice:

| Months served | Opponent cooperates | Opponent defects |
|---|---:|---:|
| **You cooperate** | 1 | 12 |
| **You defect** | 0 | 3 |

By symmetry the matrix is the same for both prisoners — this is a
symmetric two-player game.

## Implementation

The numbers are constants of
[`Game`](../../src/main/java/de/mhaller/pd/Game.java):

| Constant | Value | Applied when |
|---|---:|---|
| `Game.FREE` | 0 months | one prisoner defects, the other cooperates (betrayer) |
| `Game.MINOR_CHARGE` | 1 month | both cooperate |
| `Game.THREE_MONTH_SENTENCE` | 3 months | both defect |
| `Game.FULL_CHARGE` | 12 months | one prisoner defects, the other cooperates (cooperator) |

Each round, `Round.calculateSentences()` applies exactly one of the
three rules (`firstRule` for the asymmetric case,
`secondRuleBothSilent`, `thirdRule`) and stores the resulting
[`Sentence`](../../src/main/java/de/mhaller/pd/Sentence.java) objects
per prisoner; the benchmark and tournaments accumulate these months
over 1,000 or 200 rounds respectively.

## The Standard Notation (T, R, P, S)

Game theory usually labels the four outcomes with symbols:

- **T** (Temptation): the payoff of defecting against a cooperator.
- **R** (Reward): the payoff of mutual cooperation.
- **P** (Punishment): the payoff of mutual defection.
- **S** (Sucker): the payoff of cooperating against a defector.

This repository measures outcomes in **months of jail time**, where
*fewer is better*. Negated into utilities (utility = −months), the
matrix becomes the familiar point scale:

| Symbol | Outcome | Months (this repo) | Utility (negated months) | Tournament points |
|---|---|---:|---:|---:|
| T | defect vs. cooperate | 0 | 0 | 5 |
| R | cooperate vs. cooperate | 1 | −1 | 3 |
| P | defect vs. defect | 3 | −3 | 1 |
| S | cooperate vs. defect | 12 | −12 | 0 |

The *tournament points* column is the scale used by the group
tournament harness ([`Payoffs`](../../src/test/java/de/mhaller/pd/tournament/Payoffs.java)),
which prefers "higher is better" and maps the same ordering onto
T = 5, R = 3, P = 1, S = 0. All three representations describe the
identical game.

## Why These Numbers Make a Dilemma

A game is a Prisoner's Dilemma exactly when the payoffs obey two
orderings. In utility terms (higher is better):

1. **T > R > P > S** — tempting to defect beats mutual cooperation,
   which beats mutual defection, which beats being the sucker. In this
   repository: 0 > −1 > −3 > −12 (equivalently, in months: 0 < 1 < 3 <
   12).
2. **2R > T + S** — mutual cooperation beats the average of "I exploit
   you" and "you exploit me". Here: 2 × (−1) = −2 > 0 + (−12) = −12.

The first ordering makes defection the dominant strategy (rational in
every case); the second makes mutual cooperation collectively
superior. The tension between the two *is* the dilemma — see the
[plain-language introduction](prisoners-dilemma.md) for the full story.

## Where the Matrix Shows Up

- **Benchmark** ([BENCHMARK.md](BENCHMARK.md)): plays every strategy
  pair for 1,000 rounds and accumulates *months* (lower is better).
- **Tournament** ([tournament.md](tournament.md)): plays games of ~200
  iterations and accumulates *points* (higher is better).
- **Strategy documentation** ([strategies/](strategies/README.md)):
  each strategy page cites its average months per matchup.

Because the benchmark and the tournament use different scales for the
same matrix, always check which representation a number refers to:
months (lower is better, benchmark) versus points (higher is better,
tournament).
