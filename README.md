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
| `Random` | Cooperative 50% of the time |
| `Spite` | Defects unless opponent recently cooperated |
| `PerKind` | Cooperates for N rounds, then alternates |
| `PerNasty` | Defects for N rounds, then alternates |
| `Punisher` | Cooperates until betrayed, then defects forever |
| `GoByMajority` | Cooperates based on majority of recent opponent moves |
| `Mistrust` | Like TitForTat but starts by defecting |
| `Prober` | Tests opponent with alternating cooperation and defection |

## History

Developed in **August 2012** by Mike Haller as a learning experiment in
game theory and Java strategy patterns.

## Building

Requires Java 17+ and Maven:

```sh
mvn package
```

## Running

```sh
mvn test
```

The test suite runs all strategies against each other and prints a
benchmark of their performance.

## License

Apache License 2.0 — see [LICENSE](LICENSE).
