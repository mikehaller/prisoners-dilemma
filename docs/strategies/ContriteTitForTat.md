# ContriteTitForTat

Tit for Tat that apologises after noise-induced mistakes.

- **Also known as:** CTFT
- **Family:** reactive
- **Source:** [`ContriteTitForTatPrisoner.java`](../../src/main/java/de/mhaller/pd/ContriteTitForTatPrisoner.java)

## How it works

Identical to TitForTat as long as nobody makes mistakes. Once it receives the temptation payoff because of an error (it defected while the opponent cooperated), it cooperates for two rounds to recover mutual cooperation — even if the opponent defects during that apology.

## Winning tactic

Noise repair: where TFT would escalate after an accidental defection, CTFT actively de-escalates, which is decisive in imperfect environments.

## When it's best

In noisy games; against error-prone opponents.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,143.5 months per matchup (rank 11 of 37)
- **Best opponent:** SoftGrudger — only 1,000 months over 1,000 rounds
- **Worst opponent:** PerKind — 7,995 months over 1,000 rounds


## Specialties

- The apology is unconditional for its duration — plain TFT would retaliate immediately there.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
