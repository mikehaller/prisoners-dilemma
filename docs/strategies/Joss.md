# Joss

Tit for Tat with a sting: it occasionally defects on its own initiative.

- **Also known as:** JOSS, Naive Prober (NP)
- **Family:** reactive
- **Source:** [`JossPrisoner.java`](../../src/main/java/de/mhaller/pd/JossPrisoner.java)

## How it works

Plays essentially TitForTat, but with a small fixed probability of defecting even when the opponent cooperated.

## Winning tactic

The random sting keeps opponents guessing and lets Joss harvest the temptation payoff occasionally, while its TFT core still punishes retaliation.

## When it's best

Against forgiving opponents that tolerate occasional betrayals.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,943.1 months per matchup (rank 22 of 37)
- **Best opponent:** Spite — only 926 months over 1,000 rounds
- **Worst opponent:** FirmButFair — 5,554 months over 1,000 rounds


## Specialties

- Equivalent to the Naive Prober (NP) of the strategy catalogs.
- The sting is also its weakness: it hands retaliators a reason to punish it.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
