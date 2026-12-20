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

## Strategies in this run (20)

AlwaysCooperate, AlwaysDefect, Random, TitForTat, Mistrust, Spite,
Pavlov, Prober, PerKind, PerNasty, GoByMajority, Punisher,
TwoTitsForTat, Tasaki, HardGoByMajority, Joss, Rtft,
GenerousTitForTat, Upset, LimitedGrudge.

## Per-strategy summary

Average months per matchup across all 20 opponents (seed 42):

| Rank | Strategy | Avg months | Worst game |
|---|---|---:|---:|
| 1 | Punisher | 1,487.0 | 3,009 |
| 2 | Tasaki | 1,499.8 | 3,036 |
| 3 | LimitedGrudge | 1,649.5 | 3,009 |
| 4 | HardGoByMajority | 2,080.7 | 5,001 |
| 5 | GenerousTitForTat | 2,134.4 | 5,290 |
| 6 | GoByMajority | 2,233.4 | 6,000 |
| 7 | TwoTitsForTat | 2,262.9 | 8,004 |
| 8 | AlwaysDefect | 2,347.7 | 3,000 |
| 9 | Spite | 2,361.1 | 8,327 |
| 10 | TitForTat | 2,507.8 | 6,003 |
| 11 | Pavlov | 2,545.8 | 7,500 |
| 12 | Prober | 2,819.2 | 5,994 |
| 13 | Joss | 2,957.9 | 4,800 |
| 14 | Rtft | 3,384.1 | 5,286 |
| 15 | Mistrust | 3,466.8 | 6,000 |
| 16 | AlwaysCooperate | 3,646.1 | 12,000 |
| 17 | PerKind | 4,080.8 | 5,997 |
| 18 | Random | 4,159.8 | 7,581 |
| 19 | PerNasty | 4,506.9 | 9,003 |
| 20 | Upset | 5,187.8 | 12,000 |

## Observations

- **Conditional punishment dominates the top**: Punisher (never
  forgives), Tasaki (condemns after an observation phase) and
  LimitedGrudge (3-round grudge) occupy the three best average slots.
  In a field as hostile as this one, cooperating first and punishing
  reliably beats pure niceness.
- **Tasaki** is the only strategy that adapts: it plays TitForTat while
  it cannot yet judge the opponent, then condemns unreliable ones. Its
  worst case (3,036) is barely above AlwaysDefect's perfect 3,000 —
  strong evidence that "nice first, adapt later" is a sound meta-strategy.
- **Windowed memory pays off**: HardGoByMajority (last 5 moves, majority)
  clearly beats lifetime GoByMajority (2,080.7 vs 2,233.4), and Joss
  posts the best worst case among reactive strategies (4,800).
- **Upset** (anti-mirror) is the worst strategy: it cooperates into every
  defection and serves the full 12,000-month maximum against
  AlwaysDefect.
- **AlwaysCooperate** improved from 4,200 to 3,646 average months only
  because the field grew — the new strategies punish each other more,
  sparing the eternal cooperator somewhat.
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
| TitForTatPrisoner | PavlovPrisoner |
| SpitePrisoner | HardGoByMajorityPrisoner |
| TasakiPrisoner | GoByMajorityPrisoner |
| PunisherPrisoner | TwoTitsForTatPrisoner |
| GenerousTitForTatPrisoner | TitForTatPrisoner |
| TasakiPrisoner | SpitePrisoner |
| SpitePrisoner | TasakiPrisoner |
| PavlovPrisoner | AlwaysCooperatePrisoner |
| GenerousTitForTatPrisoner | TwoTitsForTatPrisoner |
| AlwaysCooperatePrisoner | TwoTitsForTatPrisoner |
| TitForTatPrisoner | TwoTitsForTatPrisoner |
| HardGoByMajorityPrisoner | SpitePrisoner |
| SpitePrisoner | PunisherPrisoner |
| LimitedGrudgePrisoner | SpitePrisoner |
| HardGoByMajorityPrisoner | PavlovPrisoner |
| GoByMajorityPrisoner | PavlovPrisoner |
| TitForTatPrisoner | SpitePrisoner |
| HardGoByMajorityPrisoner | TitForTatPrisoner |
| TwoTitsForTatPrisoner | SpitePrisoner |
| GenerousTitForTatPrisoner | HardGoByMajorityPrisoner |
| TwoTitsForTatPrisoner | TitForTatPrisoner |
| TitForTatPrisoner | TitForTatPrisoner |
| TwoTitsForTatPrisoner | TwoTitsForTatPrisoner |
| PunisherPrisoner | HardGoByMajorityPrisoner |
| LimitedGrudgePrisoner | TasakiPrisoner |
| PavlovPrisoner | TwoTitsForTatPrisoner |
| HardGoByMajorityPrisoner | AlwaysCooperatePrisoner |
| LimitedGrudgePrisoner | GenerousTitForTatPrisoner |
| HardGoByMajorityPrisoner | PunisherPrisoner |
| PunisherPrisoner | SpitePrisoner |
| GoByMajorityPrisoner | PunisherPrisoner |
| GenerousTitForTatPrisoner | PunisherPrisoner |
| TasakiPrisoner | TwoTitsForTatPrisoner |
| GenerousTitForTatPrisoner | AlwaysCooperatePrisoner |
| GoByMajorityPrisoner | HardGoByMajorityPrisoner |
| PunisherPrisoner | TitForTatPrisoner |
| PunisherPrisoner | GenerousTitForTatPrisoner |
| HardGoByMajorityPrisoner | LimitedGrudgePrisoner |
| AlwaysCooperatePrisoner | PavlovPrisoner |
| TasakiPrisoner | PunisherPrisoner |
| PavlovPrisoner | SpitePrisoner |
| SpitePrisoner | LimitedGrudgePrisoner |
| GenerousTitForTatPrisoner | GenerousTitForTatPrisoner |
| LimitedGrudgePrisoner | GoByMajorityPrisoner |
| TasakiPrisoner | PavlovPrisoner |
| TasakiPrisoner | LimitedGrudgePrisoner |
| PavlovPrisoner | GenerousTitForTatPrisoner |
| SpitePrisoner | TwoTitsForTatPrisoner |
| PunisherPrisoner | PavlovPrisoner |
| PavlovPrisoner | PavlovPrisoner |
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
| HardGoByMajorityPrisoner | TasakiPrisoner |
| GenerousTitForTatPrisoner | GoByMajorityPrisoner |
| PunisherPrisoner | LimitedGrudgePrisoner |
| SpitePrisoner | SpitePrisoner |
| TwoTitsForTatPrisoner | LimitedGrudgePrisoner |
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
| TitForTatPrisoner | PunisherPrisoner |
| GoByMajorityPrisoner | TitForTatPrisoner |
| GenerousTitForTatPrisoner | TasakiPrisoner |
| PavlovPrisoner | LimitedGrudgePrisoner |
| TasakiPrisoner | HardGoByMajorityPrisoner |
| SpitePrisoner | AlwaysCooperatePrisoner |
| GoByMajorityPrisoner | SpitePrisoner |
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
| TasakiPrisoner | TasakiPrisoner |
| ProberPrisoner | PavlovPrisoner |
| ProberPrisoner | ProberPrisoner |
| ProberPrisoner | TwoTitsForTatPrisoner |
| MistrustPrisoner | SpitePrisoner |
| LimitedGrudgePrisoner | PerNastyPrisoner |
| PunisherPrisoner | PerNastyPrisoner |
| TwoTitsForTatPrisoner | MistrustPrisoner |
| ProberPrisoner | SpitePrisoner |
| AlwaysCooperatePrisoner | MistrustPrisoner |
| PavlovPrisoner | ProberPrisoner |
| SpitePrisoner | MistrustPrisoner |
| SpitePrisoner | ProberPrisoner |
| TwoTitsForTatPrisoner | ProberPrisoner |
| TasakiPrisoner | PerNastyPrisoner |
| ProberPrisoner | GenerousTitForTatPrisoner |
| MistrustPrisoner | GenerousTitForTatPrisoner |
| GenerousTitForTatPrisoner | ProberPrisoner |
| GenerousTitForTatPrisoner | MistrustPrisoner |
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
| PerNastyPrisoner | PerNastyPrisoner |
| JossPrisoner | HardGoByMajorityPrisoner |
| SpitePrisoner | JossPrisoner |
| GoByMajorityPrisoner | JossPrisoner |
| AlwaysCooperatePrisoner | JossPrisoner |
| TwoTitsForTatPrisoner | JossPrisoner |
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
| RandomPrisoner | TwoTitsForTatPrisoner |
| AlwaysDefectPrisoner | RtftPrisoner |
| HardGoByMajorityPrisoner | JossPrisoner |
| LimitedGrudgePrisoner | RtftPrisoner |
| PunisherPrisoner | RtftPrisoner |
| TasakiPrisoner | RtftPrisoner |
| PerKindPrisoner | PerKindPrisoner |
| UpsetPrisoner | SpitePrisoner |
| LimitedGrudgePrisoner | UpsetPrisoner |
| AlwaysDefectPrisoner | GenerousTitForTatPrisoner |
| PavlovPrisoner | PerNastyPrisoner |
| RandomPrisoner | GoByMajorityPrisoner |
| RandomPrisoner | PerNastyPrisoner |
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
| RtftPrisoner | GenerousTitForTatPrisoner |
| MistrustPrisoner | RtftPrisoner |
| TitForTatPrisoner | RtftPrisoner |
| RtftPrisoner | TitForTatPrisoner |
| RtftPrisoner | MistrustPrisoner |
| GenerousTitForTatPrisoner | RtftPrisoner |
| JossPrisoner | GenerousTitForTatPrisoner |
| RtftPrisoner | PerNastyPrisoner |
| HardGoByMajorityPrisoner | RtftPrisoner |
| GenerousTitForTatPrisoner | AlwaysDefectPrisoner |
| TwoTitsForTatPrisoner | RtftPrisoner |
| AlwaysCooperatePrisoner | RtftPrisoner |
| SpitePrisoner | RtftPrisoner |
| GoByMajorityPrisoner | RtftPrisoner |
| UpsetPrisoner | RandomPrisoner |
| UpsetPrisoner | GenerousTitForTatPrisoner |
| JossPrisoner | UpsetPrisoner |
| RandomPrisoner | GenerousTitForTatPrisoner |
| GenerousTitForTatPrisoner | JossPrisoner |
| PavlovPrisoner | RandomPrisoner |
| PavlovPrisoner | RtftPrisoner |
| JossPrisoner | RandomPrisoner |
| UpsetPrisoner | RtftPrisoner |
| RandomPrisoner | UpsetPrisoner |
| PerKindPrisoner | PerNastyPrisoner |
| PerKindPrisoner | TwoTitsForTatPrisoner |
| UpsetPrisoner | TitForTatPrisoner |
| UpsetPrisoner | MistrustPrisoner |
| TitForTatPrisoner | UpsetPrisoner |
| MistrustPrisoner | UpsetPrisoner |
| HardGoByMajorityPrisoner | RandomPrisoner |
| RandomPrisoner | HardGoByMajorityPrisoner |
| RtftPrisoner | RandomPrisoner |
| RtftPrisoner | UpsetPrisoner |
| PerKindPrisoner | RtftPrisoner |
| PerNastyPrisoner | GenerousTitForTatPrisoner |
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
| GenerousTitForTatPrisoner | UpsetPrisoner |
| RtftPrisoner | PavlovPrisoner |
| GenerousTitForTatPrisoner | RandomPrisoner |
| ProberPrisoner | PerNastyPrisoner |
| MistrustPrisoner | PerNastyPrisoner |
| TitForTatPrisoner | PerNastyPrisoner |
| PerNastyPrisoner | TitForTatPrisoner |
| PerNastyPrisoner | MistrustPrisoner |
| PerNastyPrisoner | ProberPrisoner |
| GenerousTitForTatPrisoner | PerNastyPrisoner |
| RandomPrisoner | JossPrisoner |
| JossPrisoner | RtftPrisoner |
| ProberPrisoner | RtftPrisoner |
| RtftPrisoner | ProberPrisoner |
| PerNastyPrisoner | RtftPrisoner |
| RtftPrisoner | JossPrisoner |
| UpsetPrisoner | GoByMajorityPrisoner |
| GoByMajorityPrisoner | PerNastyPrisoner |
| HardGoByMajorityPrisoner | PerNastyPrisoner |
| TwoTitsForTatPrisoner | PerNastyPrisoner |
| SpitePrisoner | PerNastyPrisoner |
| AlwaysCooperatePrisoner | PerNastyPrisoner |
| GoByMajorityPrisoner | UpsetPrisoner |
| PerNastyPrisoner | JossPrisoner |
| JossPrisoner | PavlovPrisoner |
| PerKindPrisoner | GenerousTitForTatPrisoner |
| PerNastyPrisoner | RandomPrisoner |
| GoByMajorityPrisoner | RandomPrisoner |
| JossPrisoner | PerKindPrisoner |
| PerNastyPrisoner | PavlovPrisoner |
| PerKindPrisoner | ProberPrisoner |
| UpsetPrisoner | HardGoByMajorityPrisoner |
| MistrustPrisoner | PavlovPrisoner |
| PerKindPrisoner | TitForTatPrisoner |
| PerKindPrisoner | MistrustPrisoner |
| MistrustPrisoner | PerKindPrisoner |
| ProberPrisoner | PerKindPrisoner |
| HardGoByMajorityPrisoner | UpsetPrisoner |
| TitForTatPrisoner | PerKindPrisoner |
| PavlovPrisoner | MistrustPrisoner |
| PavlovPrisoner | JossPrisoner |
| PerKindPrisoner | JossPrisoner |
| RtftPrisoner | PerKindPrisoner |
| RandomPrisoner | PerKindPrisoner |
| RtftPrisoner | TasakiPrisoner |
| RtftPrisoner | PunisherPrisoner |
| RtftPrisoner | LimitedGrudgePrisoner |
| RtftPrisoner | AlwaysDefectPrisoner |
| GenerousTitForTatPrisoner | PerKindPrisoner |
| PavlovPrisoner | UpsetPrisoner |
| PerNastyPrisoner | UpsetPrisoner |
| UpsetPrisoner | PerKindPrisoner |
| PavlovPrisoner | PerKindPrisoner |
| TwoTitsForTatPrisoner | RandomPrisoner |
| TwoTitsForTatPrisoner | UpsetPrisoner |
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
| PavlovPrisoner | AlwaysDefectPrisoner |
| RandomPrisoner | TasakiPrisoner |
| RandomPrisoner | PunisherPrisoner |
| RandomPrisoner | AlwaysDefectPrisoner |
| PerNastyPrisoner | PerKindPrisoner |
| TwoTitsForTatPrisoner | PerKindPrisoner |
| SpitePrisoner | PerKindPrisoner |
| AlwaysCooperatePrisoner | PerKindPrisoner |
| PerNastyPrisoner | TasakiPrisoner |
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
