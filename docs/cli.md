# Command Line Interface

The command line interface (`de.mhaller.pd.cli.Cli`) is the entry
point to everything the repository can do: the round-robin strategy
benchmark, the group-based tournament and head-to-head duels between
two strategies. This document describes every command, option and
output format.

## Invocation

After `mvn package` the built jar is executable (the manifest
declares `de.mhaller.pd.cli.Cli` as the main class):

```sh
java -jar target/prisoners-dilemma-0.2.0.jar <command> [options]
```text

From a development checkout the classes can be run directly, too:

```sh
mvn -q compile
java -cp target/classes de.mhaller.pd.cli.Cli <command> [options]
```

Every invocation prints the application name and version as its first
line, for example:

```text
prisoners-dilemma 0.2.0
```

The version is the Maven project version: the jar manifest carries it
as `Implementation-Version`, and a filtered resource
(`pd-version.properties`) carries it for classpath runs as well, so
the banner always matches the build that produced it.

## Global Options

Global options are accepted **before** the command name:

| Option | Meaning |
|---|---|
| `-h`, `--help` | print the global usage text and exit with code 0 |
| `-v`, `--verbose` | verbose output (command dependent, see below) |
| `--version` | print name and version and exit with code 0 |

Without any argument the usage text is printed and the process exits
with code 1. Unknown commands and unknown options are usage errors
(they print `error: ...` plus the usage text). Single-dash options
such as `-v` are only recognised before the command; after it they are
rejected as unknown options.

### Exit Codes

| Code | Meaning |
|---:|---|
| 0 | success (including `--help` and `--version`) |
| 1 | usage error (unknown command, unknown or malformed option, wrong number of arguments) |
| 2 | runtime failure (e.g. a strategy class cannot be instantiated) |

## Strategy Names

The `simulate` command (and future extensions) accept human-readable
strategy names. Names are resolved case-insensitively and with or
without the `Prisoner` suffix, so `TitForTat`, `titfortat` and
`TitForTatPrisoner` all denote the same strategy. The registry lives
in [`de.mhaller.pd.Strategies`](../src/main/java/de/mhaller/pd/Strategies.java);
the complete list of 38 strategies with descriptions is in the
[strategy index](strategies/README.md).

## benchmark

Plays every enabled strategy against every other strategy (including
itself) for a fixed number of rounds and prints the accumulated
months of jail time served by the first prisoner per matchup, sorted
ascending (lower is better). This is the measurement behind
[BENCHMARK.md](BENCHMARK.md) and
[BENCHMARK_RESULTS.md](BENCHMARK_RESULTS.md).

### Options

| Option | Default | Meaning |
|---|---:|---|
| `--rounds <n>` | 1000 | rounds played in each matchup |
| `--seed <long>` | 42 | seed for the probabilistic strategies |
| `--help` | | print the command usage and exit |

### Output

The first line reports the configuration; then one line per matchup
(N×N lines, 37 × 37 = 1,369 by default) in the form
`StrategyA vs StrategyB<tab><tab>=> months`:

```text
prisoners-dilemma 0.2.0
benchmark: 37 strategies, 20 rounds per matchup, seed 42
AlwaysDefectPrisoner vs UpsetPrisoner		=> 0
AlwaysDefectPrisoner vs AlwaysCooperatePrisoner		=> 0
...
```

With `-v/--verbose` a progress line is printed every 100 played
matchups.

### Notes

- The benchmark set contains 37 of the 38 registered strategies:
  `ProbabilityCooperator` is excluded because its default cooperation
  probability of 0.5 duplicates `Random`.
- The matchup keys use the class simple names (`TitForTatPrisoner`),
  which is why the historical results tables and this output show the
  `Prisoner` suffix.
- A full 1,000-round benchmark is the most expensive command; use
  `--rounds 100` for a quick sanity run.

## tournament

Runs the group-based Prisoner's Dilemma tournament specified in
[tournament.md](tournament.md): groups of 2 to 5 prisoners with fixed
strategies play cross-group pairwise games; the optional modifiers
*Unknown Endgame*, *Noise*, *Evolutionary Elimination* and
*Same-Strategy Exclusion*, sudden-death tie-breakers, the individual
podium and the group winner are reported.

### Options

| Option | Default | Meaning |
|---|---:|---|
| `--preset <demo\|kinship>` | `demo` | group lineup, see below |
| `--iterations <n>` | 200 | base iterations per game |
| `--noise <p>` | 0 | probability that an intended move is flipped, in [0, 1] |
| `--seed <long>` | 42 | seed for noise, endgame jitter and probabilistic strategies |
| `--endgame` | off | unknown endgame modifier (rule 9.1) |
| `--elimination` | off | evolutionary elimination (rule 7.1) |
| `--exclusion` | off | same-strategy exclusion (rule 2.1) |
| `--help` | | print the command usage and exit |

The configuration line is echoed before the tournament starts, and
with `-v/--verbose` the active modifiers are printed as well.

### Presets

The group lineups are registered by
[`de.mhaller.pd.tournament.Groups`](../src/main/java/de/mhaller/pd/tournament/Groups.java):

- **`demo`** — six groups (Alpha to Zeta) of three or four classic
  prisoners each; the lineup of the original demo run.
- **`kinship`** — six groups centred on the group-based (Southampton
  tradition) strategies: Handshake, Fortress3, Fortress4,
  CollectiveStrategy and Southampton, alongside classic strategies.
  Its "Kinship" group demonstrates rule 1.4 (duplicates allowed): the
  two Southampton members never meet each other (rule 3.1) but do meet
  the Southampton from the "Mixed" group.

### Output

Per round: the number of played games and the round score of every
active group; with elimination, the eliminated group is announced. At
the end: the final group standings (rule 6.2), the individual podium
(rule 6.3), the tournament winner and the noise log (rule 9.3):

```text
prisoners-dilemma 0.2.0
tournament: preset kinship, 20 iterations, noise 0.00, seed 42
Tournament with 6 groups, 5 rounds, 20 iterations.

Round 1 (6 active groups)
  182 games played.
  Kinship      round score    544.4
  Fortress     round score    550.0
  ...

Final group standings (rule 6.2):
  ...
Tournament winner: Hard
Noise log (rule 9.3): 0 of 36440 intended moves were flipped.
```

### Notes

- Without noise (the default) and with fresh prisoner instances per
  game, every game is deterministic: identical pairings replay the
  same game and the round scores repeat. That is expected, not a bug.
- Use `--noise 0.05` (plus `--endgame`, `--elimination`,
  `--exclusion`) to reproduce the full-modifier demo run.

## simulate

Plays a single head-to-head duel between two named strategies over a
fixed number of rounds, without noise, and reports the months served
per prisoner plus the winner (the lower total of months wins).

### Options

| Option | Default | Meaning |
|---|---:|---|
| (positional) `<strategy-a> <strategy-b>` | | exactly two strategy names |
| `--rounds <n>` | 100 | rounds of the duel |
| `--seed <long>` | 42 | seed for the probabilistic strategies |
| `--help` | | print the command usage and exit |

### Output

Two summary lines (total months and average per round) and the winner,
or `winner: tie` on equal totals:

```text
prisoners-dilemma 0.2.0
TitForTatPrisoner: 45 months (3.8 avg over 12 rounds)
AlwaysDefectPrisoner: 33 months (2.8 avg over 12 rounds)
winner: AlwaysDefectPrisoner
```

With `-v/--verbose` every round is printed with the answers each
prisoner played and the months served. The moves are decoded from the
sentence pair of the round (each of the four possible pairs — 1/1, 3/3,
0/12 and 12/0 — identifies the move combination uniquely):

```text
round   1: TitForTatPrisoner Cooperate, AlwaysDefectPrisoner Defect | months: TitForTatPrisoner 12, AlwaysDefectPrisoner 0
round   2: TitForTatPrisoner Defect, AlwaysDefectPrisoner Defect | months: TitForTatPrisoner 3, AlwaysDefectPrisoner 3
...
```

### Examples

```sh
# the classic: TitForTat against an exploiter
java -jar target/prisoners-dilemma-0.2.0.jar simulate TitForTat AlwaysDefect --rounds 200

# Southampton strategies recognising each other across groups is a
# tournament question, but a duel shows the handshake behaviour:
java -jar target/prisoners-dilemma-0.2.0.jar -v simulate Southampton Handshake --rounds 20
```text

## Reproducibility

All commands that involve randomness (the probabilistic strategies,
tournament noise and endgame jitter) are seeded from the `pd.seed`
system property, which the CLI sets from `--seed` (default 42). The
same seed and the same arguments therefore always reproduce the same
output; change `--seed` (or omit nothing) to explore other runs.

## See Also

- [README](../README.md) — project overview and build instructions
- [BENCHMARK.md](BENCHMARK.md) — methodology and results of the
  benchmark command
- [tournament.md](tournament.md) — the tournament specification
- [strategies/](strategies/README.md) — the strategy index
- [payoff-matrix.md](payoff-matrix.md) — the payoff matrix behind all
  numbers
