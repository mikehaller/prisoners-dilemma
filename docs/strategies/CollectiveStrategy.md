# CollectiveStrategy

Opens with (C, D); matches the handshake to continue with TitForTat, otherwise switches to permanent defection.

- **Also known as:** CS
- **Family:** group
- **Source:** [`CollectiveStrategyPrisoner.java`](../../src/main/java/de/mhaller/pd/CollectiveStrategyPrisoner.java)

## How it works

Plays C and D on the first two moves. If the opponent played the same moves (C and D), it continues with TitForTat; otherwise it plays AlwaysDefect for the rest of the game.

## Winning tactic

Handshake-then-mirror: kin are identified by a mixed opening (cooperate once, defect once) and then enjoy stable TFT relationships; non-kin face unrelenting defection.

## When it's best

In multi-player group tournaments; here as a kin-detection showcase.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,602.6 months per matchup (rank 20 of 37)
- **Best opponent:** AlwaysCooperate — only 1 months over 1,000 rounds
- **Worst opponent:** Random — 4,094 months over 1,000 rounds


## Specialties

- The mixed (C, D) handshake distinguishes it from the all-defect openings of the Fortress family.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
