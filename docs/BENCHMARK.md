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
| 1 | Punisher | 1,794.2 | 3,009 |
| 2 | AlwaysDefect | 2,246.8 | 3,000 |
| 3 | GoByMajority | 2,871.8 | 6,000 |
| 4 | Pavlov | 2,969.9 | 7,500 |
| 5 | TitForTat | 3,287.7 | 6,003 |
| 6 | Prober | 3,535.6 | 5,994 |
| 7 | PerKind | 4,089.0 | 5,997 |
| 8 | Random | 4,090.6 | 7,581 |
| 9 | Mistrust | 4,118.6 | 6,000 |
| 9 | Spite | 4,118.6 | 6,000 |
| 11 | AlwaysCooperate | 4,201.0 | 12,000 |
| 12 | PerNasty | 4,661.8 | 9,003 |

## Observations

- **Punisher** is now the best average performer (1,794.2): "cooperate
  until betrayed once, then defect forever" earns the forgiveness of the
  reactive strategies without ever being farmed.
- **AlwaysDefect** has the best worst case (never more than 3,000 months
  in any single game) and the second-best average — the classic
  risk-averse choice.
- **Spite and Mistrust tie** (4,118.6, identical rows): as described in
  the README ("defects unless opponent recently cooperated"), Spite
  defects in the first round and afterwards mirrors the opponent's last
  move — exactly `MistrustPrisoner`'s behavior. The two implementations
  are behaviorally indistinguishable.
- **AlwaysCooperate** is the field's punching bag: it serves the full
  12,000-month theoretical maximum against a permanent defector (its
  mirror image, AlwaysDefectPrisoner, serves 0).
- **PerNasty** wins the single cheapest matchup (667 months vs
  GoByMajority) but is the worst strategy on average — a reminder that
  best-case rankings are meaningless without variance.
- Mutual games among the reactive strategies (TitForTat, Pavlov, GoByMajority)
  converge to exactly 1,000 months: both prisoners alternately exploit and
  retaliate to a stable rhythm.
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
| SpitePrisoner | AlwaysCooperatePrisoner |
| AlwaysDefectPrisoner | PerNastyPrisoner |
| TitForTatPrisoner | PavlovPrisoner |
| GoByMajorityPrisoner | PunisherPrisoner |
| GoByMajorityPrisoner | GoByMajorityPrisoner |
| PavlovPrisoner | GoByMajorityPrisoner |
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
| PunisherPrisoner | PavlovPrisoner |
| PavlovPrisoner | PavlovPrisoner |
| GoByMajorityPrisoner | PavlovPrisoner |
| PunisherPrisoner | AlwaysCooperatePrisoner |
| TitForTatPrisoner | GoByMajorityPrisoner |
| AlwaysCooperatePrisoner | AlwaysCooperatePrisoner |
| TitForTatPrisoner | TitForTatPrisoner |
| AlwaysCooperatePrisoner | GoByMajorityPrisoner |
| AlwaysCooperatePrisoner | PunisherPrisoner |
| PunisherPrisoner | PunisherPrisoner |
| PunisherPrisoner | GoByMajorityPrisoner |
| ProberPrisoner | PavlovPrisoner |
| ProberPrisoner | ProberPrisoner |
| PunisherPrisoner | PerNastyPrisoner |
| AlwaysCooperatePrisoner | MistrustPrisoner |
| AlwaysCooperatePrisoner | SpitePrisoner |
| PavlovPrisoner | ProberPrisoner |
| PerKindPrisoner | PavlovPrisoner |
| AlwaysDefectPrisoner | RandomPrisoner |
| PunisherPrisoner | RandomPrisoner |
| AlwaysDefectPrisoner | PavlovPrisoner |
| PerNastyPrisoner | PerNastyPrisoner |
| RandomPrisoner | RandomPrisoner |
| AlwaysDefectPrisoner | PerKindPrisoner |
| PunisherPrisoner | PerKindPrisoner |
| GoByMajorityPrisoner | PerKindPrisoner |
| PerKindPrisoner | PerKindPrisoner |
| PavlovPrisoner | PerNastyPrisoner |
| RandomPrisoner | GoByMajorityPrisoner |
| RandomPrisoner | PerNastyPrisoner |
| AlwaysDefectPrisoner | TitForTatPrisoner |
| AlwaysDefectPrisoner | ProberPrisoner |
| AlwaysDefectPrisoner | GoByMajorityPrisoner |
| AlwaysDefectPrisoner | PunisherPrisoner |
| SpitePrisoner | MistrustPrisoner |
| AlwaysDefectPrisoner | AlwaysDefectPrisoner |
| SpitePrisoner | AlwaysDefectPrisoner |
| AlwaysDefectPrisoner | MistrustPrisoner |
| SpitePrisoner | SpitePrisoner |
| MistrustPrisoner | MistrustPrisoner |
| AlwaysDefectPrisoner | SpitePrisoner |
| MistrustPrisoner | AlwaysDefectPrisoner |
| MistrustPrisoner | SpitePrisoner |
| ProberPrisoner | GoByMajorityPrisoner |
| PunisherPrisoner | SpitePrisoner |
| PunisherPrisoner | ProberPrisoner |
| PunisherPrisoner | MistrustPrisoner |
| ProberPrisoner | PunisherPrisoner |
| SpitePrisoner | PunisherPrisoner |
| GoByMajorityPrisoner | ProberPrisoner |
| MistrustPrisoner | PunisherPrisoner |
| GoByMajorityPrisoner | AlwaysDefectPrisoner |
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
| SpitePrisoner | RandomPrisoner |
| RandomPrisoner | SpitePrisoner |
| TitForTatPrisoner | RandomPrisoner |
| RandomPrisoner | PavlovPrisoner |
| ProberPrisoner | PerNastyPrisoner |
| SpitePrisoner | PerNastyPrisoner |
| MistrustPrisoner | PerNastyPrisoner |
| TitForTatPrisoner | PerNastyPrisoner |
| PerNastyPrisoner | TitForTatPrisoner |
| PerNastyPrisoner | SpitePrisoner |
| PerNastyPrisoner | MistrustPrisoner |
| PerNastyPrisoner | ProberPrisoner |
| GoByMajorityPrisoner | PerNastyPrisoner |
| AlwaysCooperatePrisoner | PerNastyPrisoner |
| PerNastyPrisoner | RandomPrisoner |
| GoByMajorityPrisoner | RandomPrisoner |
| PerNastyPrisoner | PavlovPrisoner |
| PerKindPrisoner | ProberPrisoner |
| MistrustPrisoner | PavlovPrisoner |
| SpitePrisoner | PavlovPrisoner |
| PerKindPrisoner | TitForTatPrisoner |
| PerKindPrisoner | MistrustPrisoner |
| PerKindPrisoner | SpitePrisoner |
| MistrustPrisoner | PerKindPrisoner |
| SpitePrisoner | PerKindPrisoner |
| ProberPrisoner | PerKindPrisoner |
| TitForTatPrisoner | PerKindPrisoner |
| PavlovPrisoner | SpitePrisoner |
| PavlovPrisoner | MistrustPrisoner |
| RandomPrisoner | PerKindPrisoner |
| PavlovPrisoner | PerKindPrisoner |
| ProberPrisoner | TitForTatPrisoner |
| ProberPrisoner | MistrustPrisoner |
| MistrustPrisoner | ProberPrisoner |
| PerKindPrisoner | GoByMajorityPrisoner |
| SpitePrisoner | ProberPrisoner |
| PerKindPrisoner | PunisherPrisoner |
| ProberPrisoner | SpitePrisoner |
| PerKindPrisoner | AlwaysDefectPrisoner |
| TitForTatPrisoner | MistrustPrisoner |
| MistrustPrisoner | TitForTatPrisoner |
| SpitePrisoner | TitForTatPrisoner |
| GoByMajorityPrisoner | SpitePrisoner |
| GoByMajorityPrisoner | MistrustPrisoner |
| TitForTatPrisoner | SpitePrisoner |
| MistrustPrisoner | GoByMajorityPrisoner |
| SpitePrisoner | GoByMajorityPrisoner |
| TitForTatPrisoner | ProberPrisoner |
| AlwaysCooperatePrisoner | RandomPrisoner |
| PavlovPrisoner | AlwaysDefectPrisoner |
| RandomPrisoner | PunisherPrisoner |
| RandomPrisoner | AlwaysDefectPrisoner |
| PerNastyPrisoner | PerKindPrisoner |
| AlwaysCooperatePrisoner | PerKindPrisoner |
| PerNastyPrisoner | PunisherPrisoner |
| PerNastyPrisoner | AlwaysDefectPrisoner |
| AlwaysCooperatePrisoner | ProberPrisoner |
| AlwaysCooperatePrisoner | AlwaysDefectPrisoner |
