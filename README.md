> **Archive notice:** This project is an archive of experiments from 20+ years
> ago. It is not a mature project, is not maintained, and is provided as-is
> for historical reference.

# Prisoner's Dilemma

A game-theory simulation of the classic **iterated Prisoner's Dilemma**,
pitting multiple prisoner **strategies** against each other over many
rounds and analyzing their effectiveness.

For a general-audience introduction to the problem itself — with examples
and no math required — see
[docs/prisoners-dilemma.md](docs/prisoners-dilemma.md). The exact
sentence matrix (1/3/0/12 months) and its mapping to the standard
T, R, P, S notation is documented in
[docs/payoff-matrix.md](docs/payoff-matrix.md).

## Strategies Implemented

Every strategy is documented in detail (tactic, when it's best,
benchmark performance, best and worst opponents) in the
[strategy index](docs/strategies/README.md).

| Strategy | Behavior |
|----------|----------|
| `AlwaysCooperate` | Always stays silent (AllC) |
| `AlwaysDefect` | Always betrays (AllD) |
| `TitForTat` | Cooperates first, then mirrors opponent's last move |
| `Pavlov` | Win-stay, lose-shift |
| `Random` | Cooperative 50% of the time (RAND); set `-Dpd.seed` to make it deterministic |
| `Spite` | Cooperates first, then cooperates only if the opponent cooperated within a sliding window of its last 3 moves |
| `PerKind` | Fixed cycle: defect, defect, cooperate, repeating |
| `PerNasty` | Fixed cycle: cooperate, cooperate, defect, repeating |
| `Punisher` | Cooperates until betrayed, then defects forever |
| `GoByMajority` | Soft Majority (SM): cooperates if the opponent has cooperated at least as often as it defected so far (ties go to cooperation) |
| `Mistrust` | Suspicious TitForTat (STFT): like TitForTat but starts by defecting |
| `Prober` | Probes with (cooperate, defect, defect), then plays TitForTat, betraying an opponent that cooperated twice in a row |
| `TwoTitsForTat` | Like TitForTat but retaliates only after two consecutive defections (TFTT) |
| `Tasaki` | Adaptive TitForTat: plays TitForTat, but permanently defects if the opponent defected in more than half of the first 10 rounds |
| `HardGoByMajority` | Cooperates if a majority of the opponent's last 5 moves were cooperations; defects on ties |
| `Joss` | TitForTat, but defects with 10% probability even after the opponent's cooperation (Naive Prober, NP) |
| `Rtft` | Randomized TitForTat: TitForTat on odd rounds, random on even rounds (not to be confused with Reverse TFT) |
| `GenerousTitForTat` | TitForTat, but cooperates after a defection with the payoff-derived probability g = min(1-(T-R)/(R-S), (R-P)/(T-P)) = 2/3 |
| `GradualTitForTat` | TitForTat whose punishment string grows with continued betrayals, followed by two apology rounds |
| `Upset` | Anti-mirror: always does the opposite of the opponent's last move (Reverse TitForTat, RTFT) |
| `LimitedGrudge` | TitForTat, but serves 3 rounds of defection after each betrayal before forgiving |
| `Ttft` | Like TitForTat, but answers each defection with two retaliating defections (TTFT) |
| `HardMajority` | Hard Majority (HM): defects first and on ties, cooperates only while the opponent's cooperations outnumber its defections (lifetime) |
| `RemorsefulProber` | Like Joss (Naive Prober), but cooperates for two rounds after a probe that was punished |
| `SoftGrudger` | Soft Grudger (SGRIM): like Punisher (GRIM), but punishes with the pattern D,D,D,D,C,C before resuming TitForTat |
| `FirmButFair` | FBF: cooperates except after having been the sucker (memory-one S(1,0,1,1)) |
| `ContriteTitForTat` | TFT that cooperates for two rounds after receiving the temptation payoff (noise recovery) |
| `HardTitForTat` | Hard TitForTat (HTFT): defects if the opponent defected within its last 3 moves |
| `AdaptiveTitForTat` | ATFT: estimates the opponent's cooperativeness with a continuously adapted world variable |
| `Adaptive` | Opens with 6 cooperations and 5 defections, then plays the choice with the best average score so far |
| `APavlov` | TFT for 6 rounds, then identifies and exploits the opponent type (2005 tournament winner) |
| `OmegaTitForTat` | OTFT: TFT with deadlock recovery; switches to AllD if the opponent is too random (2005 runner-up) |
| `Handshake` | Group strategy: opens D,C; cooperates forever against kin, defects forever otherwise |
| `Fortress3` | Group strategy: recognizes kin by D,D,C; punishes non-kin |
| `Fortress4` | Group strategy: recognizes kin by D,D,D,C; punishes non-kin |
| `CollectiveStrategy` | Group strategy: opens C,D; then TFT against kin, AllD against non-kin |
| `Southampton` | Southampton Group Strategy (SGS): master/slave roles after handshake recognition |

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

## Tournament

The group-based tournament harness (see
[docs/tournament.md](docs/tournament.md)) implements the spec in
`src/test/java/de/mhaller/pd/tournament/`: groups of 2-5 prisoners with
fixed strategies, cross-group pairwise games of ~200 iterations, the
optional modifiers *Unknown Endgame*, *Noise*, *Evolutionary
Elimination* and *Same-Strategy Exclusion*, sudden-death tie-breakers,
individual podium and group winner. The demo run (all modifiers active)
is `de.mhaller.pd.tournament.DemoTournament`:

```sh
mvn test-compile
java -Dpd.seed=42 -cp target/classes:target/test-classes \
     de.mhaller.pd.tournament.DemoTournament
```

A second runner, `de.mhaller.pd.tournament.GroupStrategyTournament`,
registers the group-based (Southampton tradition) strategies —
Handshake, Fortress3, Fortress4, CollectiveStrategy and Southampton —
alongside classic strategies, with **no modifiers** (fixed
200-iteration games, no noise, no elimination, no same-strategy
exclusion). Without noise and with fresh instances per game, every
round is deterministic and the round scores repeat; the winner is
decided purely by the final group scores.

```sh
java -Dpd.seed=42 -cp target/classes:target/test-classes \
     de.mhaller.pd.tournament.GroupStrategyTournament
```

## License

Apache License 2.0 — see [LICENSE](LICENSE).
