# TitForTat

Cooperates first, then simply mirrors the opponent’s last move.

- **Also known as:** TFT
- **Family:** reactive
- **Source:** [`TitForTatPrisoner.java`](../../src/main/java/de/mhaller/pd/TitForTatPrisoner.java)

## How it works

Opens with Cooperate. In every later round it plays whatever the opponent played in the previous round — an eye for an eye, a tooth for a tooth.

## Winning tactic

Its tactic is simplicity itself: be nice (never defect first), be retaliating (punish every defection immediately), be forgiving (return to cooperation as soon as the opponent does) and be clear (the opponent can always predict you). This combination won Robert Axelrod’s famous 1980 and 1984 tournaments.

## When it's best

In mixed fields where retaliators are present, so that betrayal is punished, and in environments without much noise.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,445.2 months per matchup (rank 19 of 37)
- **Best opponent:** APavlov — only 1,000 months over 1,000 rounds
- **Worst opponent:** Prober — 6,003 months over 1,000 rounds


## Specialties

- The reference point for the four properties above — every later strategy is a variant, an improvement or a reaction to TFT.
- Weak against noise: a single accidental defection can trigger an endless retaliation spiral (see ContriteTitForTat for the cure).
- Weak against strategies that exploit patterns, e.g. Prober’s final betrayal against two consecutive cooperations.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
