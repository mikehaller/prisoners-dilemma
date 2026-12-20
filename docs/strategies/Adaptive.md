# Adaptive

Opens with a fixed sequence, then always plays the move that scored better on average so far.

- **Also known as:** —
- **Family:** score-greedy
- **Source:** [`AdaptivePrisoner.java`](../../src/main/java/de/mhaller/pd/AdaptivePrisoner.java)

## How it works

Opens with six cooperations followed by five defections, then plays whichever of the two choices yielded the better average utility (negated months served) in the rounds where it was played; recomputed after every move, ties favour cooperation.

## Winning tactic

Statistical exploitation: it accumulates evidence about which move pays against this particular opponent and rides the winning side — effective against opponents whose behaviour it can score.

## When it's best

Against predictable opponents in long games; the opening sampling phase is its price of admission.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 3,832.6 months per matchup (rank 30 of 37)
- **Best opponent:** AlwaysCooperate — only 6 months over 1,000 rounds
- **Worst opponent:** Punisher — 11,886 months over 1,000 rounds


## Specialties

- Weakest against permanent retaliators: its exploratory defections are punished and remembered (its worst matchup is Punisher).

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
