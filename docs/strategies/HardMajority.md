# HardMajority

Defects first and stays hostile as long as the opponent’s defections are at least its cooperations.

- **Also known as:** HM
- **Family:** tally
- **Source:** [`HardMajorityPrisoner.java`](../../src/main/java/de/mhaller/pd/HardMajorityPrisoner.java)

## How it works

Plays Defect on the first move; over lifetime counts it thereafter defects as long as the number of the opponent’s defections is greater than or equal to the number of cooperations. Ties go to defection.

## Winning tactic

Lifelong suspicion with an arithmetic edge: the opponent must overtake it in cooperation to earn any cooperation at all.

## When it's best

Against fields of mostly-nice opponents it farms the temptation payoff; against borderline opponents the tie-break keeps the pressure on.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 3,048.1 months per matchup (rank 25 of 37)
- **Best opponent:** AlwaysCooperate — only 999 months over 1,000 rounds
- **Worst opponent:** TitForTat — 6,000 months over 1,000 rounds


## Specialties

- The hostile cousin of GoByMajority (Soft Majority): HM defects on ties and opens with defection; SM cooperates on ties and opens cooperatively.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
