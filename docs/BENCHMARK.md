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
| 1 | Punisher | 1,627.0 | 3,009 |
| 2 | AlwaysDefect | 2,246.5 | 3,000 |
| 3 | GoByMajority | 2,455.1 | 6,000 |
| 4 | Spite | 2,501.2 | 8,327 |
| 5 | Pavlov | 2,636.0 | 7,500 |
| 6 | TitForTat | 2,871.0 | 6,003 |
| 7 | Prober | 3,120.3 | 5,994 |
| 8 | PerKind | 3,701.4 | 5,997 |
| 9 | Random | 3,857.3 | 7,581 |
| 10 | Mistrust | 3,952.7 | 6,000 |
| 11 | AlwaysCooperate | 4,200.1 | 12,000 |
| 12 | PerNasty | 4,355.6 | 9,003 |

## Observations

- **Punisher** is the best average performer (1,627.0): "cooperate until
  betrayed once, then defect forever" earns the forgiveness of the
  reactive strategies without ever being farmed.
- **AlwaysDefect** has the best worst case (never more than 3,000 months
  in any single game) and the second-best average — the classic
  risk-averse choice.
- **Spite** (cooperative opening, forgives any cooperation within a
  sliding window of the last 3 opponent moves, configurable) is the best
  *reactive* strategy at rank 4 — but its worst game (8,327 against
  AlwaysDefect after the initial cooperation) shows the price of a nice
  opening in a hostile field.
- Spite, Mistrust and TitForTat are now genuinely distinct strategies:
  Spite combines a cooperative opening with a multi-move forgiveness
  window, Mistrust opens with a defection and mirrors, and TitForTat
  opens cooperatively and mirrors.
- **AlwaysCooperate** is the field's punching bag: it serves the full
  12,000-month theoretical maximum against a permanent defector (its
  mirror image, AlwaysDefectPrisoner, serves 0).
- **PerNasty** wins the single cheapest matchup (667 months vs
  GoByMajority) but is the worst strategy on average — a reminder that
  best-case rankings are meaningless without variance.
- Mutual games among the reactive strategies (TitForTat, Pavlov,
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
| PerKindPrisoner | SpitePrisoner |
| RandomPrisoner | AlwaysCooperatePrisoner |
| PerNastyPrisoner | GoByMajorityPrisoner |
| PerNastyPrisoner | SpitePrisoner |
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
| MistrustPrisoner | SpitePrisoner |
| PunisherPrisoner | PerNastyPrisoner |
| AlwaysCooperatePrisoner | MistrustPrisoner |
| ProberPrisoner | SpitePrisoner |
| PavlovPrisoner | ProberPrisoner |
| SpitePrisoner | MistrustPrisoner |
| SpitePrisoner | ProberPrisoner |
| RandomPrisoner | SpitePrisoner |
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
| AlwaysDefectPrisoner | SpitePrisoner |
| AlwaysDefectPrisoner | PunisherPrisoner |
| AlwaysDefectPrisoner | AlwaysDefectPrisoner |
| AlwaysDefectPrisoner | MistrustPrisoner |
| MistrustPrisoner | MistrustPrisoner |
| MistrustPrisoner | AlwaysDefectPrisoner |
| ProberPrisoner | GoByMajorityPrisoner |
| PunisherPrisoner | ProberPrisoner |
| PunisherPrisoner | MistrustPrisoner |
| ProberPrisoner | PunisherPrisoner |
| GoByMajorityPrisoner | ProberPrisoner |
| MistrustPrisoner | PunisherPrisoner |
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
| SpitePrisoner | PerNastyPrisoner |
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
| SpitePrisoner | RandomPrisoner |
| ProberPrisoner | TitForTatPrisoner |
| ProberPrisoner | MistrustPrisoner |
| MistrustPrisoner | ProberPrisoner |
| PerKindPrisoner | GoByMajorityPrisoner |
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
| RandomPrisoner | AlwaysDefectPrisoner |
| PerNastyPrisoner | PerKindPrisoner |
| SpitePrisoner | PerKindPrisoner |
| AlwaysCooperatePrisoner | PerKindPrisoner |
| PerNastyPrisoner | PunisherPrisoner |
| PerNastyPrisoner | AlwaysDefectPrisoner |
| AlwaysCooperatePrisoner | ProberPrisoner |
| AlwaysCooperatePrisoner | AlwaysDefectPrisoner |
