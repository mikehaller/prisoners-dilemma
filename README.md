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

![The Prisoner's Dilemma: payoff matrix — how jail sentences (months) map
to tournament points (T, R, P, S)](docs/payoff-matrix.jpg)

## Strategies Implemented

The repository implements 38 strategies. The five top scorers of the
[seed-42 benchmark](docs/BENCHMARK.md) (average months served per
matchup, lower is better):

| Rank | Strategy | Behavior | Avg months |
|---:|----------|----------|---:|
| 1 | `Punisher` | GRIM/Trigger: cooperates until betrayed once, then defects forever | 1,547.8 |
| 2 | `APavlov` | TFT for 6 rounds, then identifies and exploits the opponent type (2005 Axelrod-tournament winner) | 1,552.2 |
| 3 | `Tasaki` | Judges the opponent during an observation phase, then permanently defects if it proved unreliable | 1,558.4 |
| 4 | `HardTitForTat` | HTFT: cooperates only while the opponent has not defected within its last 3 moves | 1,684.1 |
| 5 | `LimitedGrudge` | TFT with a time-limited grudge: 3 rounds of defection after each betrayal | 1,684.1 |

The well-known basics — `TitForTat`, `Pavlov`, `AlwaysCooperate`
(AllC), `AlwaysDefect` (AllD), `GenerousTitForTat` — and every other
strategy are documented with aliases, families, tactics and full
benchmark performance in the
[strategy index](docs/strategies/README.md), one page per strategy
under [docs/strategies/](docs/strategies/).

## History

Developed in **August 2012** by Mike Haller as a learning experiment in
game theory and Java strategy patterns.

Extended in **December 2026**: the project was revived and extended with
additional strategies, a group tournament implementation and extensive
documentation by a coding agent (pi.dev), running a local
Qwen4-35b-a3b model on the basalt engine on a GeForce RTX 5060 Ti
(16 GB VRAM).

## Building

Requires Java 17+ and Maven:

```sh
mvn package
```

## Linting

Three linters keep the sources and docs clean; all of them run
automatically as a git pre-commit hook (see below):

- **Java (Checkstyle)** — ruleset in
  [config/checkstyle/checkstyle.xml](config/checkstyle/checkstyle.xml)
  (unused/redundant/star imports, equals-hashCode pairs, switch
  defaults, fall-through, trailing newlines). Bound to the `validate`
  phase, so every `mvn verify` enforces it; standalone:
  `mvn checkstyle:check`.
- **Javadoc** — `maven-javadoc-plugin` with `doclint=all` and
  `failOnError`; every public API must have complete, well-formed
  documentation. Standalone: `mvn javadoc:javadoc`.
- **Markdown (markdownlint-cli2)** — configuration in
  [.markdownlint.json](.markdownlint.json). Install once with
  `npm install`, then run `npm run lint:md`.

### Pre-commit hook

The repository ships a hook in [.githooks/pre-commit](.githooks/pre-commit)
that runs all three linters (Checkstyle, Javadoc doclint,
markdownlint) and refuses the commit on any violation. Enable it once
per clone with:

```sh
git config core.hooksPath .githooks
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
