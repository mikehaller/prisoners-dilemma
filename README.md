> **Archive notice:** This project is an archive of experiments from 20+ years
> ago. It is not a mature project, is not maintained, and is provided as-is
> for historical reference.
>
> **Legal notice:** This project is **not legally cleared for open-sourcing**.
> Any license file in this repository is historical and does not grant rights
> of reuse.

# Prisoner's Dilemma

A game-theory simulation of the classic **iterated Prisoner's Dilemma**,
pitting multiple prisoner **strategies** against each other over many
rounds and analyzing their effectiveness.

## Strategies Implemented

| Strategy | Behavior |
|----------|----------|
| `AlwaysCooperate` | Always stays silent |
| `AlwaysDefect` | Always betrays |
| `TitForTat` | Cooperates first, then mirrors opponent's last move |
| `Pavlov` | Win-stay, lose-shift |
| `Random` | Cooperative 50% of the time; set `-Dpd.seed` to make it deterministic |
| `Spite` | Cooperates first, then cooperates only if the opponent cooperated within a sliding window of its last 3 moves |
| `PerKind` | Fixed cycle: defect, defect, cooperate, repeating |
| `PerNasty` | Fixed cycle: cooperate, cooperate, defect, repeating |
| `Punisher` | Cooperates until betrayed, then defects forever |
| `GoByMajority` | Cooperates if the opponent has cooperated at least as often as it defected so far (ties go to cooperation) |
| `Mistrust` | Like TitForTat but starts by defecting |
| `Prober` | Probes with (cooperate, defect, defect), then plays TitForTat, betraying an opponent that cooperated twice in a row |
| `TwoTitsForTat` | Like TitForTat but retaliates only after two consecutive defections (SEP: Tit for Two Tats, TFTT) |
| `Tasaki` | Adaptive TitForTat: plays TitForTat, but permanently defects if the opponent defected in more than half of the first 10 rounds |
| `HardGoByMajority` | Cooperates if a majority of the opponent's last 5 moves were cooperations; defects on ties |
| `Joss` | TitForTat, but defects with 10% probability even after the opponent's cooperation |
| `Rtft` | Randomized TitForTat: TitForTat on odd rounds, random on even rounds |
| `GenerousTitForTat` | TitForTat, but cooperates after a defection with the payoff-derived probability g = min(1-(T-R)/(R-S), (R-P)/(T-P)) = 2/3 |
| `GradualTitForTat` | TitForTat whose punishment string grows with continued betrayals, followed by two apology rounds |
| `Upset` | Anti-mirror: always does the opposite of the opponent's last move |
| `LimitedGrudge` | TitForTat, but serves 3 rounds of defection after each betrayal before forgiving |

## History

Developed in **August 2012** by Mike Haller as a learning experiment in
game theory and Java strategy patterns.

## Building

Requires Java 17+ and Maven:

```sh
mvn package
```

## Running

Unit tests (game rules and strategy behaviour):

```sh
mvn test
```

The strategy benchmark is not a JUnit test; it is a runner with a
`main` method that plays every strategy against every other strategy for
1,000 rounds each:

```sh
java -Dpd.seed=42 -cp target/classes:target/test-classes de.mhaller.pd.BenchmarkTest
```

Pass `-Dpd.seed=<long>` for reproducible results. Documented results of
the last seeded run can be found in [docs/BENCHMARK.md](docs/BENCHMARK.md).

## License

Apache License 2.0 — see [LICENSE](LICENSE).
