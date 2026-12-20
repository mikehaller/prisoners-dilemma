# Prober

Probes the opponent with a fixed opening sequence, then plays TitForTat — but exploits sustained cooperation with one final betrayal.

- **Also known as:** —
- **Family:** probing
- **Source:** [`ProberPrisoner.java`](../../src/main/java/de/mhaller/pd/ProberPrisoner.java)

## How it works

Opens with the probing sequence (C, D, D). Afterwards it defers to an internal TitForTat, except that whenever the opponent’s two most recent answers were both Cooperate, it betrays once.

## Winning tactic

Identification plus exploitation: the probe reveals the opponent’s type early, and the final betrayal harvests the temptation payoff from opponents that settle into cooperation.

## When it's best

Against cooperative opponents that do not punish a single interleaved defection.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,631.7 months per matchup (rank 21 of 37)
- **Best opponent:** AlwaysCooperate — only 1 months over 1,000 rounds
- **Worst opponent:** Mistrust — 5,994 months over 1,000 rounds


## Specialties

- Variants exist that probe with (D, C, C) instead; the catalogue descriptions differ.
- Its exploits are what Prober’s victims (e.g. TitForTat) remember as its worst matchup.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
