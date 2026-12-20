# Ttft

Tit for Tat that answers every defection with two defections.

- **Also known as:** TTFT (doubled retaliation)
- **Family:** reactive
- **Source:** [`TtftPrisoner.java`](../../src/main/java/de/mhaller/pd/TtftPrisoner.java)

## How it works

Plays TitForTat’s mirroring, except that each defection of the opponent is answered with two retaliating defections.

## Winning tactic

Over-proportionate punishment: the cost of betraying TTFT is doubled, which strongly deters opportunistic defection.

## When it's best

Against fields where single-round retaliation is not enough to deter.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,003.3 months per matchup (rank 8 of 37)
- **Best opponent:** Pavlov — only 1,000 months over 1,000 rounds
- **Worst opponent:** PerKind — 5,007 months over 1,000 rounds


## Specialties

- Naming note: do not confuse this with TwoTitsForTat (TFTT), the tolerant strategy that forgives a single defection. TTFT is the aggressive sibling.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
