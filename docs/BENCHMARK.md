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
Pavlov, Prober, PerKind, PerNasty, GoByMajority, Punisher.

## Per-strategy summary

Average months per matchup across all 12 opponents (seed 42):

| Rank | Strategy | Avg months | Worst game |
|---|---|---:|---:|
| 1 | Spite | 1,627.0 | 3,009 |
| 1 | Punisher | 1,627.0 | 3,009 |
| 3 | AlwaysDefect | 2,246.5 | 3,000 |
| 4 | GoByMajority | 2,455.1 | 6,000 |
| 5 | Pavlov | 2,636.0 | 7,500 |
| 6 | TitForTat | 2,871.0 | 6,003 |
| 7 | Prober | 3,286.6 | 5,994 |
| 8 | Mistrust | 4,119.1 | 6,000 |
| 9 | PerKind | 4,172.0 | 5,997 |
| 10 | AlwaysCooperate | 4,200.1 | 12,000 |
| 11 | Random | 4,379.3 | 7,581 |
| 12 | PerNasty | 5,048.2 | 9,003 |

## Observations

- **Spite and Punisher tie for the best average** (1,627.0): both
  implement "cooperate until betrayed once, then defect forever", so their
  rows are identical by construction.
- **AlwaysDefect** has the best worst case (never more than 3,000 months
  in any single game) and the second-best average — the classic
  risk-averse choice.
- **AlwaysCooperate** is the field's punching bag: it serves the full
  12,000-month theoretical maximum against a permanent defector (its
  mirror image, AlwaysDefectPrisoner, serves 0).
- **PerNasty** wins the single cheapest matchup (667 months vs
  GoByMajority) but is the worst strategy on average — a reminder that
  best-case rankings are meaningless without variance.
- Mutual games among the reactive strategies (TitForTat, Pavlov, Spite,
  Punisher, GoByMajority) converge to exactly 1,000 months: both
  prisoners alternately exploit and retaliate to a stable rhythm.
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
| PunisherPrisoner | SpitePrisoner |
| GoByMajorityPrisoner | PunisherPrisoner |
| GoByMajorityPrisoner | GoByMajorityPrisoner |
| PavlovPrisoner | GoByMajorityPrisoner |
| SpitePrisoner | PavlovPrisoner |
| PunisherPrisoner | TitForTatPrisoner |
| TitForTatPrisoner | AlwaysCooperatePrisoner |
| PavlovPrisoner | PunisherPrisoner |
| PavlovPrisoner | AlwaysCooperatePrisoner |
| PavlovPrisoner | TitForTatPrisoner |
| TitForTatPrisoner | PunisherPrisoner |
| AlwaysCooperatePrisoner | TitForTatPrisoner |
| GoByMajorityPrisoner | TitForTatPrisoner |
| GoByMajorityPrisoner | AlwaysCooperatePrisoner |
| AlwaysCooperatePrisoner | PavlovPrisoner |
| SpitePrisoner | TitForTatPrisoner |
| SpitePrisoner | AlwaysCooperatePrisoner |
| PavlovPrisoner | SpitePrisoner |
| GoByMajorityPrisoner | SpitePrisoner |
| SpitePrisoner | PunisherPrisoner |
| PunisherPrisoner | PavlovPrisoner |
| PavlovPrisoner | PavlovPrisoner |
| GoByMajorityPrisoner | PavlovPrisoner |
| PunisherPrisoner | AlwaysCooperatePrisoner |
| TitForTatPrisoner | SpitePrisoner |
| TitForTatPrisoner | GoByMajorityPrisoner |
| SpitePrisoner | SpitePrisoner |
| AlwaysCooperatePrisoner | AlwaysCooperatePrisoner |
| TitForTatPrisoner | TitForTatPrisoner |
| AlwaysCooperatePrisoner | GoByMajorityPrisoner |
| AlwaysCooperatePrisoner | SpitePrisoner |
| AlwaysCooperatePrisoner | PunisherPrisoner |
| SpitePrisoner | GoByMajorityPrisoner |
| PunisherPrisoner | PunisherPrisoner |
| PunisherPrisoner | GoByMajorityPrisoner |
| ProberPrisoner | PavlovPrisoner |
| ProberPrisoner | ProberPrisoner |
| SpitePrisoner | PerNastyPrisoner |
| PunisherPrisoner | PerNastyPrisoner |
| AlwaysCooperatePrisoner | MistrustPrisoner |
| PavlovPrisoner | ProberPrisoner |
| PerKindPrisoner | PavlovPrisoner |
| AlwaysDefectPrisoner | RandomPrisoner |
| PunisherPrisoner | RandomPrisoner |
| SpitePrisoner | RandomPrisoner |
| AlwaysDefectPrisoner | PavlovPrisoner |
| PerNastyPrisoner | PerNastyPrisoner |
| RandomPrisoner | RandomPrisoner |
| AlwaysDefectPrisoner | PerKindPrisoner |
| PunisherPrisoner | PerKindPrisoner |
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
| AlwaysDefectPrisoner | PunisherPrisoner |
| AlwaysDefectPrisoner | AlwaysDefectPrisoner |
| AlwaysDefectPrisoner | MistrustPrisoner |
| MistrustPrisoner | MistrustPrisoner |
| MistrustPrisoner | AlwaysDefectPrisoner |
| ProberPrisoner | GoByMajorityPrisoner |
| SpitePrisoner | MistrustPrisoner |
| PunisherPrisoner | ProberPrisoner |
| PunisherPrisoner | MistrustPrisoner |
| ProberPrisoner | PunisherPrisoner |
| SpitePrisoner | ProberPrisoner |
| GoByMajorityPrisoner | ProberPrisoner |
| MistrustPrisoner | PunisherPrisoner |
| ProberPrisoner | SpitePrisoner |
| MistrustPrisoner | SpitePrisoner |
| GoByMajorityPrisoner | AlwaysDefectPrisoner |
| SpitePrisoner | AlwaysDefectPrisoner |
| PunisherPrisoner | AlwaysDefectPrisoner |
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
| PerKindPrisoner | PunisherPrisoner |
| PerKindPrisoner | AlwaysDefectPrisoner |
| TitForTatPrisoner | MistrustPrisoner |
| MistrustPrisoner | TitForTatPrisoner |
| GoByMajorityPrisoner | MistrustPrisoner |
| MistrustPrisoner | GoByMajorityPrisoner |
| TitForTatPrisoner | ProberPrisoner |
| AlwaysCooperatePrisoner | RandomPrisoner |
| PavlovPrisoner | AlwaysDefectPrisoner |
| RandomPrisoner | PunisherPrisoner |
| RandomPrisoner | SpitePrisoner |
| RandomPrisoner | AlwaysDefectPrisoner |
| PerNastyPrisoner | PerKindPrisoner |
| AlwaysCooperatePrisoner | PerKindPrisoner |
| PerNastyPrisoner | PunisherPrisoner |
| PerNastyPrisoner | SpitePrisoner |
| PerNastyPrisoner | AlwaysDefectPrisoner |
| AlwaysCooperatePrisoner | ProberPrisoner |
| AlwaysCooperatePrisoner | AlwaysDefectPrisoner |
