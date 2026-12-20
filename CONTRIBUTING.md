# Contributing

Thank you for your interest in improving the Prisoner's Dilemma
simulation! This project is open source under the
[Apache License 2.0](LICENSE) and welcomes bug reports, new strategies,
documentation improvements and tooling. This document explains how to
build and lint the project, and how to contribute via forks and pull
requests.

## Getting Started

Requirements: Java 17+, Maven, and Node.js (only for the markdown
lint). The build is plain Maven:

```sh
mvn test       # unit tests (game rules, strategies, tournament)
mvn package    # builds the executable CLI jar
mvn verify     # tests + checkstyle + everything CI enforces
```

Run the CLI after packaging:

```sh
java -jar target/prisoners-dilemma-0.1.0.jar --help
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

## Project Conventions

- **Indentation:** tabs.
- **Javadoc:** every public class and method is documented
  (`doclint=all` is enforced); author tag `@author Mike Haller` for
  original sources, yours for yours.
- **Strategies:** implement `Prisoner` (usually via
  `AbstractPrisoner`), register the strategy in
  [`Strategies`](src/main/java/de/mhaller/pd/Strategies.java), and
  document it in `docs/strategies/<Name>.md` plus the index
  `docs/strategies/README.md`. Strategies that require infinitely
  repeated games are deliberately out of scope.
- **Docs stay in sync:** code changes that alter behaviour, commands
  or numbers must update `README.md` and the affected files under
  `docs/`.
- **Tests:** new behaviour comes with JUnit tests in `src/test/java`;
  `mvn verify` must pass before you open a pull request.

## Contributing via Fork and Pull Request

The project is developed on GitHub using the fork-and-branch workflow:

1. **Fork** the repository (`mikehaller/prisoners-dilemma`) on GitHub
   and clone your fork:

   ```sh
   git clone https://github.com/<your-user>/prisoners-dilemma.git
   cd prisoners-dilemma
   git remote add upstream https://github.com/mikehaller/prisoners-dilemma.git
   ```

2. **Create a topic branch** off `main` for your change:

   ```sh
   git checkout -b my-change main
   ```

3. **Make your change.** Keep it focused: one bug fix, one strategy or
   one documentation improvement per pull request is easier to review
   than a bundle of unrelated edits. Follow the
   [project conventions](#project-conventions) above and enable the
   pre-commit hook so lint failures are caught before the commit.

4. **Verify locally** before pushing:

   ```sh
   mvn verify
   npm run lint:md
   ```

5. **Push** the branch to your fork and **open a pull request**
   against `main` of the upstream repository. In the pull request
   description, explain *what* the change does and *why*, link related
   issues, and mention anything reviewers should pay special attention
   to.

6. **Review.** The CI workflow (`.github/workflows/build.yml`) runs
   `mvn --batch-mode verify` on every push and pull request; a green
   build is a prerequisite for review. Maintainers may ask for
   changes — push follow-up commits to the same branch and the pull
   request updates automatically.

Small fixes (typo fixes, doc tweaks) are also welcome as pull
requests; for anything larger, please open an issue first to discuss
the design so your effort lands in the direction the project wants to
go.

## Reporting Issues

Please use the GitHub issue tracker for bugs and feature requests. For
bug reports, include:

- what you ran (the exact command line),
- what you expected to happen,
- what happened instead (output, stack traces),
- your environment (Java version, OS), and
- the seed you used (`--seed`), since most commands are otherwise
  reproducible.

## License

By submitting a contribution you agree that it is licensed under the
[Apache License 2.0](LICENSE), the license of this project.
