# Mistrust

Tit for Tat that starts with a defection.

- **Also known as:** STFT (Suspicious Tit for Tat)
- **Family:** reactive
- **Source:** [`MistrustPrisoner.java`](../../src/main/java/de/mhaller/pd/MistrustPrisoner.java)

## How it works

Plays Defect in the first round and mirrors the opponent afterwards, exactly like TitForTat.

## Winning tactic

Avoids being suckered in the opening round: it never grants the temptation payoff to an opponent that would exploit a cooperative opening. Against another STFT-style opponent it settles into mutual defection quickly, which is the price of caution.

## When it's best

Against fields with exploiters that punish a cooperative first move.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 3,351.4 months per matchup (rank 28 of 37)
- **Best opponent:** TwoTitsForTat — only 999 months over 1,000 rounds
- **Worst opponent:** AdaptiveTitForTat — 6,000 months over 1,000 rounds


## Specialties

- Sometimes called the Suspicious TFT in strategy catalogs.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
