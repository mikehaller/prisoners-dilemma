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

- The probabilistic strategies (`Random`, `Joss`, `Rtft`,
  `GenerousTitForTat`) honor the `pd.seed` system property. The results
  below were produced with a fixed seed and are reproducible:

  ```sh
  mvn package
  java -Dpd.seed=42 -cp target/classes:target/test-classes de.mhaller.pd.BenchmarkTest
  ```

## Strategies in this run (21)

AlwaysCooperate, AlwaysDefect, Random, TitForTat, Mistrust, Spite,
Pavlov, Prober, PerKind, PerNasty, GoByMajority, Punisher,
TwoTitsForTat, Tasaki, HardGoByMajority, Joss, Rtft,
GenerousTitForTat, Upset, LimitedGrudge, GradualTitForTat.

Not benchmarked: `ProbabilityCooperator` (SEP: Cp) — its default
p = 0.5 would merely duplicate Random.

## Per-strategy summary

Average months per matchup across all 21 opponents (seed 42):

| Rank | Strategy | Avg months | Worst game |
|---|---|---:|---:|
| 1 | Punisher (a.k.a. GRIM/Trigger) | 1,463.8 | 3,009 |
| 2 | Tasaki | 1,476.0 | 3,036 |
| 3 | LimitedGrudge | 1,618.5 | 3,009 |
| 4 | GradualTitForTat | 1,960.8 | 5,007 |
| 5 | HardGoByMajority | 2,029.2 | 5,001 |
| 6 | GoByMajority | 2,174.7 | 6,000 |
| 7 | TwoTitsForTat (a.k.a. TFTT) | 2,202.8 | 8,004 |
| 8 | AlwaysDefect | 2,295.3 | 3,000 |
| 9 | Spite | 2,296.3 | 8,327 |
| 10 | TitForTat | 2,436.0 | 6,003 |
| 11 | Pavlov | 2,472.1 | 7,500 |
| 12 | GenerousTitForTat | 2,554.3 | 8,922 |
| 13 | Prober | 2,722.7 | 5,994 |
| 14 | Joss | 2,845.8 | 4,800 |
| 15 | Rtft | 3,268.2 | 5,286 |
| 16 | Mistrust | 3,339.3 | 6,000 |
| 17 | AlwaysCooperate | 3,520.0 | 12,000 |
| 18 | PerKind | 3,990.6 | 5,997 |
| 19 | Random | 4,042.1 | 7,581 |
| 20 | PerNasty | 4,394.8 | 9,003 |
| 21 | Upset | 5,025.5 | 12,000 |

## Observations

- **Conditional punishment dominates the top**: Punisher (GRIM), Tasaki
  (adaptive) and LimitedGrudge occupy the three best average slots. In a
  field as hostile as this one, cooperating first and punishing reliably
  beats pure niceness.
- **GradualTitForTat** enters at rank 4: escalating-but-apologising
  retaliation is a strong compromise between TFT's niceness and
  GRIM's rigidity, and it beats both of its parents' extremes.
- **GenerousTitForTat fell from rank 5 to 12** after its forgiveness
  probability was corrected from an arbitrary 10% to the canonical
  payoff-derived g = 2/3: forgiving two thirds of all betrayals is too
  kind for this hostile field, and it now suffers the full 8,922 months
  against AlwaysDefect.
- **Windowed memory pays off**: HardGoByMajority (last 5 moves, majority)
  clearly beats lifetime GoByMajority, and Joss posts the best worst case
  among reactive strategies (4,800).
- **Upset** (anti-mirror) is the worst strategy: it cooperates into every
  defection and serves the full 12,000-month maximum against
  AlwaysDefect.
- Mutual games among the reactive strategies converge to exactly 1,000
  months: both prisoners alternately exploit and retaliate to a stable
  rhythm.
- The benchmark only records the *first* prisoner's sentence; because
  every ordered pair (A,B) and (B,A) is played, the summary table above
  fairly aggregates both perspectives.

## Full results (seed 42, 1,000 rounds per matchup)

| Matchup | Months (1,000 rounds, first prisoner) |
|---|---:|
| AlwaysDefectPrisoner | UpsetPrisoner |
| AlwaysDefectPrisoner | AlwaysCooperatePrisoner |
| UpsetPrisoner | AlwaysCooperatePrisoner |
| ProberPrisoner | AlwaysCooperatePrisoner |
| ProberPrisoner | UpsetPrisoner |
| PunisherPrisoner | UpsetPrisoner |
| TasakiPrisoner | UpsetPrisoner |
| PerKindPrisoner | AlwaysCooperatePrisoner |
| PerKindPrisoner | SpitePrisoner |
| RandomPrisoner | AlwaysCooperatePrisoner |
| PerNastyPrisoner | SpitePrisoner |
| PerNastyPrisoner | TwoTitsForTatPrisoner |
| PerNastyPrisoner | AlwaysCooperatePrisoner |
| PerNastyPrisoner | GoByMajorityPrisoner |
| PerNastyPrisoner | HardGoByMajorityPrisoner |
| RtftPrisoner | TwoTitsForTatPrisoner |
| RtftPrisoner | GoByMajorityPrisoner |
| RtftPrisoner | SpitePrisoner |
| RtftPrisoner | AlwaysCooperatePrisoner |
| JossPrisoner | GoByMajorityPrisoner |
| JossPrisoner | SpitePrisoner |
| JossPrisoner | AlwaysCooperatePrisoner |
| JossPrisoner | TwoTitsForTatPrisoner |
| AlwaysDefectPrisoner | PerNastyPrisoner |
| MistrustPrisoner | AlwaysCooperatePrisoner |
| MistrustPrisoner | TwoTitsForTatPrisoner |
| GradualTitForTatPrisoner | TitForTatPrisoner |
| TitForTatPrisoner | PavlovPrisoner |
| SpitePrisoner | HardGoByMajorityPrisoner |
| TasakiPrisoner | GoByMajorityPrisoner |
| GradualTitForTatPrisoner | TwoTitsForTatPrisoner |
| PunisherPrisoner | TwoTitsForTatPrisoner |
| GenerousTitForTatPrisoner | TitForTatPrisoner |
| TasakiPrisoner | SpitePrisoner |
| SpitePrisoner | TasakiPrisoner |
| SpitePrisoner | GradualTitForTatPrisoner |
| PavlovPrisoner | AlwaysCooperatePrisoner |
| GenerousTitForTatPrisoner | TwoTitsForTatPrisoner |
| AlwaysCooperatePrisoner | TwoTitsForTatPrisoner |
| TitForTatPrisoner | TwoTitsForTatPrisoner |
| HardGoByMajorityPrisoner | SpitePrisoner |
| GradualTitForTatPrisoner | TasakiPrisoner |
| SpitePrisoner | PunisherPrisoner |
| LimitedGrudgePrisoner | SpitePrisoner |
| HardGoByMajorityPrisoner | PavlovPrisoner |
| GoByMajorityPrisoner | PavlovPrisoner |
| GradualTitForTatPrisoner | GenerousTitForTatPrisoner |
| TitForTatPrisoner | SpitePrisoner |
| HardGoByMajorityPrisoner | TitForTatPrisoner |
| TwoTitsForTatPrisoner | SpitePrisoner |
| GenerousTitForTatPrisoner | HardGoByMajorityPrisoner |
| TwoTitsForTatPrisoner | TitForTatPrisoner |
| TitForTatPrisoner | TitForTatPrisoner |
| TwoTitsForTatPrisoner | TwoTitsForTatPrisoner |
| GradualTitForTatPrisoner | SpitePrisoner |
| PunisherPrisoner | HardGoByMajorityPrisoner |
| GenerousTitForTatPrisoner | GradualTitForTatPrisoner |
| LimitedGrudgePrisoner | TasakiPrisoner |
| PavlovPrisoner | TwoTitsForTatPrisoner |
| HardGoByMajorityPrisoner | AlwaysCooperatePrisoner |
| LimitedGrudgePrisoner | GenerousTitForTatPrisoner |
| TitForTatPrisoner | GradualTitForTatPrisoner |
| HardGoByMajorityPrisoner | PunisherPrisoner |
| PunisherPrisoner | SpitePrisoner |
| GoByMajorityPrisoner | PunisherPrisoner |
| GenerousTitForTatPrisoner | PunisherPrisoner |
| TasakiPrisoner | TwoTitsForTatPrisoner |
| GenerousTitForTatPrisoner | AlwaysCooperatePrisoner |
| GoByMajorityPrisoner | HardGoByMajorityPrisoner |
| PunisherPrisoner | GradualTitForTatPrisoner |
| PunisherPrisoner | TitForTatPrisoner |
| PunisherPrisoner | GenerousTitForTatPrisoner |
| GradualTitForTatPrisoner | GradualTitForTatPrisoner |
| HardGoByMajorityPrisoner | LimitedGrudgePrisoner |
| GoByMajorityPrisoner | GradualTitForTatPrisoner |
| AlwaysCooperatePrisoner | PavlovPrisoner |
| TasakiPrisoner | PunisherPrisoner |
| PavlovPrisoner | SpitePrisoner |
| SpitePrisoner | LimitedGrudgePrisoner |
| GenerousTitForTatPrisoner | GenerousTitForTatPrisoner |
| LimitedGrudgePrisoner | GoByMajorityPrisoner |
| TasakiPrisoner | PavlovPrisoner |
| TasakiPrisoner | LimitedGrudgePrisoner |
| GradualTitForTatPrisoner | HardGoByMajorityPrisoner |
| PavlovPrisoner | GenerousTitForTatPrisoner |
| SpitePrisoner | TwoTitsForTatPrisoner |
| PunisherPrisoner | PavlovPrisoner |
| PavlovPrisoner | PavlovPrisoner |
| GradualTitForTatPrisoner | AlwaysCooperatePrisoner |
| HardGoByMajorityPrisoner | GoByMajorityPrisoner |
| GoByMajorityPrisoner | GenerousTitForTatPrisoner |
| AlwaysCooperatePrisoner | GenerousTitForTatPrisoner |
| GenerousTitForTatPrisoner | LimitedGrudgePrisoner |
| AlwaysCooperatePrisoner | SpitePrisoner |
| GoByMajorityPrisoner | TasakiPrisoner |
| TwoTitsForTatPrisoner | TasakiPrisoner |
| AlwaysCooperatePrisoner | PunisherPrisoner |
| GenerousTitForTatPrisoner | PavlovPrisoner |
| HardGoByMajorityPrisoner | GenerousTitForTatPrisoner |
| HardGoByMajorityPrisoner | TwoTitsForTatPrisoner |
| LimitedGrudgePrisoner | TitForTatPrisoner |
| TwoTitsForTatPrisoner | GoByMajorityPrisoner |
| TitForTatPrisoner | HardGoByMajorityPrisoner |
| TwoTitsForTatPrisoner | GenerousTitForTatPrisoner |
| GoByMajorityPrisoner | LimitedGrudgePrisoner |
| GoByMajorityPrisoner | TwoTitsForTatPrisoner |
| GoByMajorityPrisoner | GoByMajorityPrisoner |
| PavlovPrisoner | TasakiPrisoner |
| HardGoByMajorityPrisoner | GradualTitForTatPrisoner |
| HardGoByMajorityPrisoner | HardGoByMajorityPrisoner |
| TitForTatPrisoner | LimitedGrudgePrisoner |
| TitForTatPrisoner | AlwaysCooperatePrisoner |
| PavlovPrisoner | PunisherPrisoner |
| PavlovPrisoner | TitForTatPrisoner |
| AlwaysCooperatePrisoner | TitForTatPrisoner |
| TwoTitsForTatPrisoner | PunisherPrisoner |
| GoByMajorityPrisoner | AlwaysCooperatePrisoner |
| LimitedGrudgePrisoner | PunisherPrisoner |
| LimitedGrudgePrisoner | PavlovPrisoner |
| LimitedGrudgePrisoner | AlwaysCooperatePrisoner |
| SpitePrisoner | TitForTatPrisoner |
| LimitedGrudgePrisoner | HardGoByMajorityPrisoner |
| TasakiPrisoner | AlwaysCooperatePrisoner |
| GradualTitForTatPrisoner | LimitedGrudgePrisoner |
| LimitedGrudgePrisoner | GradualTitForTatPrisoner |
| HardGoByMajorityPrisoner | TasakiPrisoner |
| GenerousTitForTatPrisoner | GoByMajorityPrisoner |
| GradualTitForTatPrisoner | PavlovPrisoner |
| PavlovPrisoner | GradualTitForTatPrisoner |
| PunisherPrisoner | LimitedGrudgePrisoner |
| SpitePrisoner | SpitePrisoner |
| AlwaysCooperatePrisoner | GradualTitForTatPrisoner |
| TwoTitsForTatPrisoner | LimitedGrudgePrisoner |
| GradualTitForTatPrisoner | GoByMajorityPrisoner |
| SpitePrisoner | GoByMajorityPrisoner |
| AlwaysCooperatePrisoner | HardGoByMajorityPrisoner |
| PunisherPrisoner | PunisherPrisoner |
| AlwaysCooperatePrisoner | LimitedGrudgePrisoner |
| TasakiPrisoner | GenerousTitForTatPrisoner |
| PavlovPrisoner | HardGoByMajorityPrisoner |
| TwoTitsForTatPrisoner | PavlovPrisoner |
| LimitedGrudgePrisoner | TwoTitsForTatPrisoner |
| PavlovPrisoner | GoByMajorityPrisoner |
| SpitePrisoner | PavlovPrisoner |
| PunisherPrisoner | TasakiPrisoner |
| GradualTitForTatPrisoner | PunisherPrisoner |
| TitForTatPrisoner | PunisherPrisoner |
| GoByMajorityPrisoner | TitForTatPrisoner |
| GenerousTitForTatPrisoner | TasakiPrisoner |
| PavlovPrisoner | LimitedGrudgePrisoner |
| TasakiPrisoner | HardGoByMajorityPrisoner |
| SpitePrisoner | AlwaysCooperatePrisoner |
| GoByMajorityPrisoner | SpitePrisoner |
| TasakiPrisoner | GradualTitForTatPrisoner |
| SpitePrisoner | GenerousTitForTatPrisoner |
| LimitedGrudgePrisoner | LimitedGrudgePrisoner |
| PunisherPrisoner | AlwaysCooperatePrisoner |
| TitForTatPrisoner | GoByMajorityPrisoner |
| AlwaysCooperatePrisoner | AlwaysCooperatePrisoner |
| GenerousTitForTatPrisoner | SpitePrisoner |
| TwoTitsForTatPrisoner | AlwaysCooperatePrisoner |
| TasakiPrisoner | TitForTatPrisoner |
| AlwaysCooperatePrisoner | GoByMajorityPrisoner |
| TwoTitsForTatPrisoner | HardGoByMajorityPrisoner |
| TitForTatPrisoner | GenerousTitForTatPrisoner |
| AlwaysCooperatePrisoner | TasakiPrisoner |
| TitForTatPrisoner | TasakiPrisoner |
| PunisherPrisoner | GoByMajorityPrisoner |
| TwoTitsForTatPrisoner | GradualTitForTatPrisoner |
| TasakiPrisoner | TasakiPrisoner |
| ProberPrisoner | PavlovPrisoner |
| ProberPrisoner | ProberPrisoner |
| ProberPrisoner | TwoTitsForTatPrisoner |
| MistrustPrisoner | GradualTitForTatPrisoner |
| MistrustPrisoner | SpitePrisoner |
| LimitedGrudgePrisoner | PerNastyPrisoner |
| PunisherPrisoner | PerNastyPrisoner |
| TwoTitsForTatPrisoner | MistrustPrisoner |
| ProberPrisoner | SpitePrisoner |
| AlwaysCooperatePrisoner | MistrustPrisoner |
| ProberPrisoner | GenerousTitForTatPrisoner |
| ProberPrisoner | GradualTitForTatPrisoner |
| PavlovPrisoner | ProberPrisoner |
| MistrustPrisoner | GenerousTitForTatPrisoner |
| SpitePrisoner | MistrustPrisoner |
| GradualTitForTatPrisoner | MistrustPrisoner |
| GradualTitForTatPrisoner | ProberPrisoner |
| SpitePrisoner | ProberPrisoner |
| GenerousTitForTatPrisoner | ProberPrisoner |
| AlwaysDefectPrisoner | GenerousTitForTatPrisoner |
| GenerousTitForTatPrisoner | MistrustPrisoner |
| TwoTitsForTatPrisoner | ProberPrisoner |
| TasakiPrisoner | PerNastyPrisoner |
| JossPrisoner | GenerousTitForTatPrisoner |
| RtftPrisoner | HardGoByMajorityPrisoner |
| RandomPrisoner | SpitePrisoner |
| PerKindPrisoner | PavlovPrisoner |
| PerKindPrisoner | UpsetPrisoner |
| UpsetPrisoner | PerNastyPrisoner |
| UpsetPrisoner | PavlovPrisoner |
| AlwaysDefectPrisoner | RandomPrisoner |
| PunisherPrisoner | RandomPrisoner |
| AlwaysDefectPrisoner | PavlovPrisoner |
| TasakiPrisoner | RandomPrisoner |
| UpsetPrisoner | GenerousTitForTatPrisoner |
| RtftPrisoner | GenerousTitForTatPrisoner |
| PerNastyPrisoner | PerNastyPrisoner |
| JossPrisoner | HardGoByMajorityPrisoner |
| RandomPrisoner | GenerousTitForTatPrisoner |
| SpitePrisoner | JossPrisoner |
| GoByMajorityPrisoner | JossPrisoner |
| AlwaysCooperatePrisoner | JossPrisoner |
| TwoTitsForTatPrisoner | JossPrisoner |
| PerNastyPrisoner | GenerousTitForTatPrisoner |
| PerKindPrisoner | GenerousTitForTatPrisoner |
| RandomPrisoner | RandomPrisoner |
| RtftPrisoner | RtftPrisoner |
| UpsetPrisoner | UpsetPrisoner |
| AlwaysDefectPrisoner | PerKindPrisoner |
| GoByMajorityPrisoner | PerKindPrisoner |
| PunisherPrisoner | PerKindPrisoner |
| HardGoByMajorityPrisoner | PerKindPrisoner |
| LimitedGrudgePrisoner | PerKindPrisoner |
| TasakiPrisoner | PerKindPrisoner |
| LimitedGrudgePrisoner | RandomPrisoner |
| GenerousTitForTatPrisoner | JossPrisoner |
| RandomPrisoner | TwoTitsForTatPrisoner |
| AlwaysDefectPrisoner | RtftPrisoner |
| HardGoByMajorityPrisoner | JossPrisoner |
| LimitedGrudgePrisoner | RtftPrisoner |
| PunisherPrisoner | RtftPrisoner |
| TasakiPrisoner | RtftPrisoner |
| PerKindPrisoner | PerKindPrisoner |
| RtftPrisoner | GradualTitForTatPrisoner |
| UpsetPrisoner | SpitePrisoner |
| LimitedGrudgePrisoner | UpsetPrisoner |
| PavlovPrisoner | PerNastyPrisoner |
| JossPrisoner | GradualTitForTatPrisoner |
| RandomPrisoner | GoByMajorityPrisoner |
| RandomPrisoner | PerNastyPrisoner |
| GradualTitForTatPrisoner | JossPrisoner |
| JossPrisoner | JossPrisoner |
| PunisherPrisoner | JossPrisoner |
| LimitedGrudgePrisoner | JossPrisoner |
| JossPrisoner | LimitedGrudgePrisoner |
| JossPrisoner | PunisherPrisoner |
| TasakiPrisoner | JossPrisoner |
| JossPrisoner | TasakiPrisoner |
| AlwaysDefectPrisoner | TwoTitsForTatPrisoner |
| AlwaysDefectPrisoner | TitForTatPrisoner |
| AlwaysDefectPrisoner | ProberPrisoner |
| AlwaysDefectPrisoner | JossPrisoner |
| AlwaysDefectPrisoner | TasakiPrisoner |
| AlwaysDefectPrisoner | PunisherPrisoner |
| AlwaysDefectPrisoner | HardGoByMajorityPrisoner |
| AlwaysDefectPrisoner | GradualTitForTatPrisoner |
| AlwaysDefectPrisoner | LimitedGrudgePrisoner |
| AlwaysDefectPrisoner | GoByMajorityPrisoner |
| AlwaysDefectPrisoner | SpitePrisoner |
| AlwaysDefectPrisoner | AlwaysDefectPrisoner |
| MistrustPrisoner | AlwaysDefectPrisoner |
| AlwaysDefectPrisoner | MistrustPrisoner |
| MistrustPrisoner | MistrustPrisoner |
| ProberPrisoner | LimitedGrudgePrisoner |
| LimitedGrudgePrisoner | ProberPrisoner |
| MistrustPrisoner | HardGoByMajorityPrisoner |
| PunisherPrisoner | MistrustPrisoner |
| ProberPrisoner | GoByMajorityPrisoner |
| HardGoByMajorityPrisoner | MistrustPrisoner |
| GoByMajorityPrisoner | ProberPrisoner |
| MistrustPrisoner | PunisherPrisoner |
| LimitedGrudgePrisoner | MistrustPrisoner |
| HardGoByMajorityPrisoner | ProberPrisoner |
| MistrustPrisoner | LimitedGrudgePrisoner |
| PunisherPrisoner | ProberPrisoner |
| ProberPrisoner | PunisherPrisoner |
| ProberPrisoner | HardGoByMajorityPrisoner |
| HardGoByMajorityPrisoner | AlwaysDefectPrisoner |
| PunisherPrisoner | AlwaysDefectPrisoner |
| TasakiPrisoner | AlwaysDefectPrisoner |
| ProberPrisoner | AlwaysDefectPrisoner |
| LimitedGrudgePrisoner | AlwaysDefectPrisoner |
| GoByMajorityPrisoner | AlwaysDefectPrisoner |
| SpitePrisoner | AlwaysDefectPrisoner |
| JossPrisoner | AlwaysDefectPrisoner |
| TitForTatPrisoner | AlwaysDefectPrisoner |
| GradualTitForTatPrisoner | AlwaysDefectPrisoner |
| TwoTitsForTatPrisoner | AlwaysDefectPrisoner |
| ProberPrisoner | TasakiPrisoner |
| TasakiPrisoner | ProberPrisoner |
| MistrustPrisoner | TasakiPrisoner |
| TasakiPrisoner | MistrustPrisoner |
| PerKindPrisoner | RandomPrisoner |
| MistrustPrisoner | JossPrisoner |
| JossPrisoner | MistrustPrisoner |
| JossPrisoner | ProberPrisoner |
| ProberPrisoner | JossPrisoner |
| UpsetPrisoner | TwoTitsForTatPrisoner |
| JossPrisoner | TitForTatPrisoner |
| TitForTatPrisoner | JossPrisoner |
| MistrustPrisoner | RtftPrisoner |
| TitForTatPrisoner | RtftPrisoner |
| RtftPrisoner | TitForTatPrisoner |
| RtftPrisoner | MistrustPrisoner |
| GradualTitForTatPrisoner | RtftPrisoner |
| RtftPrisoner | PerNastyPrisoner |
| GenerousTitForTatPrisoner | RtftPrisoner |
| HardGoByMajorityPrisoner | RtftPrisoner |
| TwoTitsForTatPrisoner | RtftPrisoner |
| AlwaysCooperatePrisoner | RtftPrisoner |
| SpitePrisoner | RtftPrisoner |
| GoByMajorityPrisoner | RtftPrisoner |
| UpsetPrisoner | RandomPrisoner |
| RandomPrisoner | GradualTitForTatPrisoner |
| JossPrisoner | UpsetPrisoner |
| PavlovPrisoner | RandomPrisoner |
| PavlovPrisoner | RtftPrisoner |
| JossPrisoner | RandomPrisoner |
| UpsetPrisoner | RtftPrisoner |
| RandomPrisoner | UpsetPrisoner |
| PerKindPrisoner | PerNastyPrisoner |
| PerKindPrisoner | TwoTitsForTatPrisoner |
| GradualTitForTatPrisoner | UpsetPrisoner |
| UpsetPrisoner | TitForTatPrisoner |
| UpsetPrisoner | MistrustPrisoner |
| TitForTatPrisoner | UpsetPrisoner |
| MistrustPrisoner | UpsetPrisoner |
| UpsetPrisoner | GradualTitForTatPrisoner |
| HardGoByMajorityPrisoner | RandomPrisoner |
| RandomPrisoner | HardGoByMajorityPrisoner |
| RtftPrisoner | RandomPrisoner |
| RtftPrisoner | UpsetPrisoner |
| PerKindPrisoner | RtftPrisoner |
| RandomPrisoner | TitForTatPrisoner |
| ProberPrisoner | RandomPrisoner |
| RandomPrisoner | ProberPrisoner |
| MistrustPrisoner | RandomPrisoner |
| RandomPrisoner | MistrustPrisoner |
| TitForTatPrisoner | RandomPrisoner |
| RandomPrisoner | PavlovPrisoner |
| JossPrisoner | PerNastyPrisoner |
| UpsetPrisoner | JossPrisoner |
| RandomPrisoner | RtftPrisoner |
| RtftPrisoner | PavlovPrisoner |
| ProberPrisoner | PerNastyPrisoner |
| MistrustPrisoner | PerNastyPrisoner |
| TitForTatPrisoner | PerNastyPrisoner |
| GradualTitForTatPrisoner | PerNastyPrisoner |
| PerNastyPrisoner | TitForTatPrisoner |
| PerNastyPrisoner | GradualTitForTatPrisoner |
| PerNastyPrisoner | MistrustPrisoner |
| PerNastyPrisoner | ProberPrisoner |
| GradualTitForTatPrisoner | RandomPrisoner |
| RandomPrisoner | JossPrisoner |
| JossPrisoner | RtftPrisoner |
| ProberPrisoner | RtftPrisoner |
| RtftPrisoner | ProberPrisoner |
| PerNastyPrisoner | RtftPrisoner |
| RtftPrisoner | JossPrisoner |
| GenerousTitForTatPrisoner | PerNastyPrisoner |
| UpsetPrisoner | GoByMajorityPrisoner |
| GoByMajorityPrisoner | PerNastyPrisoner |
| HardGoByMajorityPrisoner | PerNastyPrisoner |
| TwoTitsForTatPrisoner | PerNastyPrisoner |
| SpitePrisoner | PerNastyPrisoner |
| AlwaysCooperatePrisoner | PerNastyPrisoner |
| GoByMajorityPrisoner | UpsetPrisoner |
| PerNastyPrisoner | JossPrisoner |
| JossPrisoner | PavlovPrisoner |
| PerNastyPrisoner | RandomPrisoner |
| GoByMajorityPrisoner | RandomPrisoner |
| JossPrisoner | PerKindPrisoner |
| PerNastyPrisoner | PavlovPrisoner |
| PerKindPrisoner | ProberPrisoner |
| UpsetPrisoner | HardGoByMajorityPrisoner |
| PerKindPrisoner | GradualTitForTatPrisoner |
| MistrustPrisoner | PavlovPrisoner |
| PerKindPrisoner | TitForTatPrisoner |
| PerKindPrisoner | MistrustPrisoner |
| MistrustPrisoner | PerKindPrisoner |
| ProberPrisoner | PerKindPrisoner |
| HardGoByMajorityPrisoner | UpsetPrisoner |
| TitForTatPrisoner | PerKindPrisoner |
| GradualTitForTatPrisoner | PerKindPrisoner |
| PavlovPrisoner | MistrustPrisoner |
| PavlovPrisoner | JossPrisoner |
| PerKindPrisoner | JossPrisoner |
| RtftPrisoner | PerKindPrisoner |
| RandomPrisoner | PerKindPrisoner |
| RtftPrisoner | TasakiPrisoner |
| RtftPrisoner | PunisherPrisoner |
| RtftPrisoner | LimitedGrudgePrisoner |
| RtftPrisoner | AlwaysDefectPrisoner |
| PavlovPrisoner | UpsetPrisoner |
| PerNastyPrisoner | UpsetPrisoner |
| UpsetPrisoner | PerKindPrisoner |
| PavlovPrisoner | PerKindPrisoner |
| TwoTitsForTatPrisoner | RandomPrisoner |
| TwoTitsForTatPrisoner | UpsetPrisoner |
| GenerousTitForTatPrisoner | RandomPrisoner |
| SpitePrisoner | RandomPrisoner |
| PerKindPrisoner | TasakiPrisoner |
| ProberPrisoner | TitForTatPrisoner |
| PerKindPrisoner | LimitedGrudgePrisoner |
| MistrustPrisoner | ProberPrisoner |
| PerKindPrisoner | HardGoByMajorityPrisoner |
| ProberPrisoner | MistrustPrisoner |
| PerKindPrisoner | GoByMajorityPrisoner |
| PerKindPrisoner | PunisherPrisoner |
| PerKindPrisoner | AlwaysDefectPrisoner |
| MistrustPrisoner | TitForTatPrisoner |
| TitForTatPrisoner | MistrustPrisoner |
| GoByMajorityPrisoner | MistrustPrisoner |
| MistrustPrisoner | GoByMajorityPrisoner |
| TitForTatPrisoner | ProberPrisoner |
| AlwaysCooperatePrisoner | RandomPrisoner |
| UpsetPrisoner | LimitedGrudgePrisoner |
| SpitePrisoner | UpsetPrisoner |
| RandomPrisoner | LimitedGrudgePrisoner |
| GenerousTitForTatPrisoner | PerKindPrisoner |
| GenerousTitForTatPrisoner | UpsetPrisoner |
| PavlovPrisoner | AlwaysDefectPrisoner |
| RandomPrisoner | TasakiPrisoner |
| RandomPrisoner | PunisherPrisoner |
| RandomPrisoner | AlwaysDefectPrisoner |
| PerNastyPrisoner | PerKindPrisoner |
| TwoTitsForTatPrisoner | PerKindPrisoner |
| SpitePrisoner | PerKindPrisoner |
| AlwaysCooperatePrisoner | PerKindPrisoner |
| PerNastyPrisoner | TasakiPrisoner |
| GenerousTitForTatPrisoner | AlwaysDefectPrisoner |
| PerNastyPrisoner | LimitedGrudgePrisoner |
| PerNastyPrisoner | PunisherPrisoner |
| PerNastyPrisoner | AlwaysDefectPrisoner |
| UpsetPrisoner | TasakiPrisoner |
| UpsetPrisoner | PunisherPrisoner |
| UpsetPrisoner | ProberPrisoner |
| AlwaysCooperatePrisoner | UpsetPrisoner |
| AlwaysCooperatePrisoner | ProberPrisoner |
| UpsetPrisoner | AlwaysDefectPrisoner |
| AlwaysCooperatePrisoner | AlwaysDefectPrisoner |
