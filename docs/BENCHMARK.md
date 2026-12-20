# Benchmark Results

Game-theory benchmark of the iterated Prisoner's Dilemma strategies
implemented in this project, run by `de.mhaller.pd.BenchmarkTest`.

## Methodology

- Every enabled strategy is paired against every other strategy
  (including itself), producing an N×N matrix of 1,000-round games.
- For each matchup, the benchmark accumulates the **total months of jail
  time served by the first prisoner** (`p1`) over all 1,000 rounds.
- Results are printed sorted by that total (ascending — lower is better).
- Payoff per round (see `Round.java`):

  | Answer pair | Sentence (each) |
  |---|---|
  | Both Cooperate | 1 month (`MINOR_CHARGE`) |
  | Both Defect | 3 months (`THREE_MONTH_SENTENCE`) |
  | One Defects, one Cooperates | betrayer: 0 months, cooperator: 12 months (`FULL_CHARGE`) |

- `RandomPrisoner` honors the `pd.seed` system property. The results
  below were produced with a fixed seed and are reproducible:

  ```sh
  mvn package
  java -Dpd.seed=42 -cp target/classes:target/test-classes de.mhaller.pd.BenchmarkTest
  ```

## Strategies in this run

AlwaysCooperate, AlwaysDefect, Random, TitForTat, Mistrust, Spite,
Pavlov, Prober, PerKind, PerNasty, GoByMajority.
(`PunisherPrisoner` is disabled — the class itself is commented out.)

## Per-strategy summary

Average months per matchup across all 11 opponents (seed 42):

| Rank | Strategy | Avg months | Worst game |
|---|---|---:|---:|
| 1 | Spite | 1,684.0 | 3,009 |
| 2 | AlwaysDefect | 2,178.3 | 3,000 |
| 3 | GoByMajority | 2,587.4 | 6,000 |
| 4 | Pavlov | 2,784.7 | 7,500 |
| 5 | TitForTat | 3,041.1 | 6,003 |
| 6 | Prober | 3,312.1 | 5,994 |
| 7 | PerKind | 4,006.4 | 5,997 |
| 8 | Random | 4,089.5 | 7,581 |
| 9 | Mistrust | 4,220.3 | 6,000 |
| 10 | AlwaysCooperate | 4,491.0 | 12,000 |
| 11 | PerNasty | 4,690.9 | 9,003 |

## Observations

- **Spite** is the strongest average performer in this field: aggressive
  against betrayals but returns to cooperation once the opponent cools
  off, which rewards the retaliating strategies with mutual cooperation
  (1,000-month equilibria against TitForTat, Pavlov, GoByMajority).
- **AlwaysDefect** has the best worst case (never more than 3,000 months
  in any single game) and the lowest average after Spite — the classic
  risk-averse choice.
- **AlwaysCooperate** is the field's punching bag: it serves the full
  12,000-month theoretical maximum against a permanent defector
  (its mirror image, AlwaysDefectPrisoner, serves 0).
- **PerNasty** wins the single cheapest matchup (667 months vs
  GoByMajority) but is the worst strategy on average — a reminder that
  best-case rankings are meaningless without variance.
- Mutual games among the reactive strategies (TitForTat, Pavlov, Spite,
  GoByMajority) converge to exactly 1,000 months: both prisoners
  alternately exploit and retaliate to a stable rhythm.
- The benchmark only records the *first* prisoner's sentence; because
  every ordered pair (A,B) and (B,A) is played, the summary table above
  fairly aggregates both perspectives.

## Full results (seed 42, 1,000 rounds per matchup)

| Matchup | Months (1,000 rounds, first prisoner) |
|---|---:|
| AlwaysDefectPrisoner | AlwaysCooperatePrisoner |
| ProberPrisoner | AlwaysCooperatePrisoner |
| PerKindPrisoner | AlwaysCooperatePrisoner |
| RandomPrisoner | AlwaysCooperatePrisoner |
| PerNastyPrisoner | GoByMajorityPrisoner |
| PerNastyPrisoner | AlwaysCooperatePrisoner |
| MistrustPrisoner | AlwaysCooperatePrisoner |
| AlwaysDefectPrisoner | PerNastyPrisoner |
| TitForTatPrisoner | PavlovPrisoner |
| GoByMajorityPrisoner | GoByMajorityPrisoner |
| PavlovPrisoner | GoByMajorityPrisoner |
| SpitePrisoner | PavlovPrisoner |
| TitForTatPrisoner | AlwaysCooperatePrisoner |
| PavlovPrisoner | AlwaysCooperatePrisoner |
| PavlovPrisoner | TitForTatPrisoner |
| AlwaysCooperatePrisoner | TitForTatPrisoner |
| GoByMajorityPrisoner | TitForTatPrisoner |
| GoByMajorityPrisoner | AlwaysCooperatePrisoner |
| AlwaysCooperatePrisoner | PavlovPrisoner |
| SpitePrisoner | TitForTatPrisoner |
| SpitePrisoner | AlwaysCooperatePrisoner |
| PavlovPrisoner | SpitePrisoner |
| GoByMajorityPrisoner | SpitePrisoner |
| PavlovPrisoner | PavlovPrisoner |
| GoByMajorityPrisoner | PavlovPrisoner |
| TitForTatPrisoner | SpitePrisoner |
| TitForTatPrisoner | GoByMajorityPrisoner |
| SpitePrisoner | SpitePrisoner |
| AlwaysCooperatePrisoner | AlwaysCooperatePrisoner |
| TitForTatPrisoner | TitForTatPrisoner |
| AlwaysCooperatePrisoner | GoByMajorityPrisoner |
| AlwaysCooperatePrisoner | SpitePrisoner |
| SpitePrisoner | GoByMajorityPrisoner |
| ProberPrisoner | PavlovPrisoner |
| ProberPrisoner | ProberPrisoner |
| SpitePrisoner | PerNastyPrisoner |
| AlwaysCooperatePrisoner | MistrustPrisoner |
| PavlovPrisoner | ProberPrisoner |
| PerKindPrisoner | PavlovPrisoner |
| AlwaysDefectPrisoner | RandomPrisoner |
| SpitePrisoner | RandomPrisoner |
| AlwaysDefectPrisoner | PavlovPrisoner |
| PerNastyPrisoner | PerNastyPrisoner |
| RandomPrisoner | RandomPrisoner |
| AlwaysDefectPrisoner | PerKindPrisoner |
| GoByMajorityPrisoner | PerKindPrisoner |
| SpitePrisoner | PerKindPrisoner |
| PerKindPrisoner | PerKindPrisoner |
| PavlovPrisoner | PerNastyPrisoner |
| RandomPrisoner | GoByMajorityPrisoner |
| RandomPrisoner | PerNastyPrisoner |
| AlwaysDefectPrisoner | TitForTatPrisoner |
| AlwaysDefectPrisoner | ProberPrisoner |
| AlwaysDefectPrisoner | GoByMajorityPrisoner |
| AlwaysDefectPrisoner | SpitePrisoner |
| AlwaysDefectPrisoner | AlwaysDefectPrisoner |
| AlwaysDefectPrisoner | MistrustPrisoner |
| MistrustPrisoner | MistrustPrisoner |
| MistrustPrisoner | AlwaysDefectPrisoner |
| ProberPrisoner | GoByMajorityPrisoner |
| SpitePrisoner | MistrustPrisoner |
| SpitePrisoner | ProberPrisoner |
| GoByMajorityPrisoner | ProberPrisoner |
| ProberPrisoner | SpitePrisoner |
| MistrustPrisoner | SpitePrisoner |
| GoByMajorityPrisoner | AlwaysDefectPrisoner |
| SpitePrisoner | AlwaysDefectPrisoner |
| ProberPrisoner | AlwaysDefectPrisoner |
| TitForTatPrisoner | AlwaysDefectPrisoner |
| PerKindPrisoner | RandomPrisoner |
| PavlovPrisoner | RandomPrisoner |
| PerKindPrisoner | PerNastyPrisoner |
| RandomPrisoner | TitForTatPrisoner |
| RandomPrisoner | ProberPrisoner |
| ProberPrisoner | RandomPrisoner |
| MistrustPrisoner | RandomPrisoner |
| RandomPrisoner | MistrustPrisoner |
| TitForTatPrisoner | RandomPrisoner |
| RandomPrisoner | PavlovPrisoner |
| ProberPrisoner | PerNastyPrisoner |
| MistrustPrisoner | PerNastyPrisoner |
| TitForTatPrisoner | PerNastyPrisoner |
| PerNastyPrisoner | TitForTatPrisoner |
| PerNastyPrisoner | MistrustPrisoner |
| PerNastyPrisoner | ProberPrisoner |
| GoByMajorityPrisoner | PerNastyPrisoner |
| AlwaysCooperatePrisoner | PerNastyPrisoner |
| PerNastyPrisoner | RandomPrisoner |
| GoByMajorityPrisoner | RandomPrisoner |
| PerNastyPrisoner | PavlovPrisoner |
| PerKindPrisoner | ProberPrisoner |
| MistrustPrisoner | PavlovPrisoner |
| PerKindPrisoner | TitForTatPrisoner |
| PerKindPrisoner | MistrustPrisoner |
| MistrustPrisoner | PerKindPrisoner |
| ProberPrisoner | PerKindPrisoner |
| TitForTatPrisoner | PerKindPrisoner |
| PavlovPrisoner | MistrustPrisoner |
| RandomPrisoner | PerKindPrisoner |
| PavlovPrisoner | PerKindPrisoner |
| ProberPrisoner | TitForTatPrisoner |
| ProberPrisoner | MistrustPrisoner |
| MistrustPrisoner | ProberPrisoner |
| PerKindPrisoner | GoByMajorityPrisoner |
| PerKindPrisoner | SpitePrisoner |
| PerKindPrisoner | AlwaysDefectPrisoner |
| TitForTatPrisoner | MistrustPrisoner |
| MistrustPrisoner | TitForTatPrisoner |
| GoByMajorityPrisoner | MistrustPrisoner |
| MistrustPrisoner | GoByMajorityPrisoner |
| TitForTatPrisoner | ProberPrisoner |
| AlwaysCooperatePrisoner | RandomPrisoner |
| PavlovPrisoner | AlwaysDefectPrisoner |
| RandomPrisoner | SpitePrisoner |
| RandomPrisoner | AlwaysDefectPrisoner |
| PerNastyPrisoner | PerKindPrisoner |
| AlwaysCooperatePrisoner | PerKindPrisoner |
| PerNastyPrisoner | SpitePrisoner |
| PerNastyPrisoner | AlwaysDefectPrisoner |
| AlwaysCooperatePrisoner | ProberPrisoner |
| AlwaysCooperatePrisoner | AlwaysDefectPrisoner |
