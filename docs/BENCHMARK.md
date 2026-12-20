# Benchmark Results

Game-theory benchmark of the iterated Prisoner's Dilemma strategies
implemented in this project, run by the `benchmark` command of the
command line interface (`de.mhaller.pd.cli.Cli`).
The command reference is [cli.md](cli.md).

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
  `GenerousTitForTat`, `RemorsefulProber`) honor the `pd.seed` system
  property. The results below were produced with a fixed seed and are
  reproducible:

  ```sh
  mvn package
  java -jar target/prisoners-dilemma-0.1.0.jar benchmark --seed 42
  ```

## Strategies in this run (37)

Classics: AlwaysCooperate, AlwaysDefect, Random, TitForTat, Mistrust,
Spite, Pavlov, Prober, PerKind, PerNasty, GoByMajority, Punisher.

Catalog strategies: TwoTitsForTat, Tasaki, HardGoByMajority, Joss,
Rtft, GenerousTitForTat, Upset, LimitedGrudge, GradualTitForTat, Ttft,
HardMajority, RemorsefulProber, SoftGrudger, FirmButFair,
ContriteTitForTat, HardTitForTat.

Adaptive/heuristic: AdaptiveTitForTat, Adaptive, APavlov,
OmegaTitForTat.

Group (Southampton-style): Handshake, Fortress3, Fortress4,
CollectiveStrategy, Southampton.

Not benchmarked: `ProbabilityCooperator` (SEP: Cp) — its default
p = 0.5 would merely duplicate Random.

## Per-strategy summary

Average months per matchup across all 37 opponents (seed 42):

| Rank | Strategy | Avg months | Worst game |
|---|---|---:|---:|
| 1 | Punisher (a.k.a. GRIM/Trigger) | 1,547.8 | 3,009 |
| 2 | APavlov | 1,552.2 | 3,018 |
| 3 | Tasaki | 1,558.4 | 3,036 |
| 4 | HardTitForTat | 1,684.1 | 3,009 |
| 5 | LimitedGrudge | 1,684.1 | 3,009 |
| 6 | HardGoByMajority | 1,975.6 | 5,001 |
| 7 | GradualTitForTat | 1,998.5 | 5,007 |
| 8 | Ttft | 2,003.3 | 5,007 |
| 9 | AdaptiveTitForTat | 2,099.6 | 6,000 |
| 10 | GoByMajority | 2,133.8 | 6,000 |
| 11 | ContriteTitForTat | 2,143.5 | 7,995 |
| 12 | TwoTitsForTat | 2,201.7 | 8,004 |
| 13 | SoftGrudger | 2,283.1 | 5,997 |
| 14 | OmegaTitForTat | 2,328.3 | 7,500 |
| 15 | Spite | 2,339.2 | 8,327 |
| 16 | Handshake | 2,375.3 | 3,009 |
| 17 | AlwaysDefect | 2,423.1 | 3,000 |
| 18 | Southampton | 2,429.0 | 3,018 |
| 19 | TitForTat | 2,445.2 | 6,003 |
| 20 | CollectiveStrategy | 2,602.6 | 4,094 |
| 21 | Prober | 2,631.7 | 5,994 |
| 22 | Joss | 2,943.1 | 5,554 |
| 23 | Pavlov | 2,949.5 | 7,500 |
| 24 | RemorsefulProber | 2,966.1 | 6,099 |
| 25 | HardMajority | 3,048.1 | 6,000 |
| 26 | FirmButFair | 3,168.0 | 7,500 |
| 27 | GenerousTitForTat | 3,173.3 | 8,928 |
| 28 | Mistrust | 3,351.4 | 6,000 |
| 29 | Rtft | 3,696.1 | 5,378 |
| 30 | Adaptive | 3,832.6 | 11,886 |
| 31 | Fortress4 | 3,849.7 | 5,997 |
| 32 | AlwaysCooperate | 4,232.8 | 12,000 |
| 33 | PerKind | 4,546.0 | 5,997 |
| 34 | Fortress3 | 4,622.4 | 7,500 |
| 35 | Random | 4,711.8 | 7,581 |
| 36 | PerNasty | 5,457.4 | 9,003 |
| 37 | Upset | 6,165.4 | 12,000 |

## Observations

- **Identification-based play takes the silver medals**: APavlov (rank 2)
  essentially ties Punisher — in a field of 37, correctly identifying and
  exploiting the opponent type is worth as much as never forgiving.
- **Conditional punishment still dominates the top**: GRIM/Punisher,
  APavlov, Tasaki, HardTitForTat and LimitedGrudge occupy the five best
  average slots.
- **The strict window works**: HardTitForTat (defect if any of the last
  3 moves were defections) ties LimitedGrudge at rank 4 with a worst case
  of only 3,009 months.
- **Group strategies survive two-player play**: Handshake ranks 16 with a
  perfect 3,009-month worst case (it never loses to a defector twice),
  while Fortress3/4 and the Southampton roles do noticeably worse — kin
  recognition alone does not pay off against a field this hostile.
- **Windowed memory pays off**: HardGoByMajority beats lifetime
  GoByMajority, and the adaptive world-variable strategies
  (AdaptiveTitForTat, rank 9) beat pure TFT.
- **The score-greedy Adaptive strategy is a trap**: it serves up to
  11,886 months against AlwaysCooperate — exploiting the only opponent
  that lets it — and lands at rank 30.
- **Upset** (anti-mirror / Reverse TFT) remains the worst strategy.
- Mutual games among the reactive strategies converge to exactly 1,000
  months: both prisoners alternately exploit and retaliate to a stable
  rhythm.
- The benchmark only records the *first* prisoner's sentence; because
  every ordered pair (A,B) and (B,A) is played, the summary table above
  fairly aggregates both perspectives.

## Full results (seed 42, 1,000 rounds per matchup)

The complete 1,369-matchup table lives in
[BENCHMARK_RESULTS.md](BENCHMARK_RESULTS.md).
