# Tasaki

Watches the opponent during an observation phase and condemns it to permanent defection if it proved unreliable.

- **Also known as:** —
- **Family:** judging
- **Source:** [`TasakiPrisoner.java`](../../src/main/java/de/mhaller/pd/TasakiPrisoner.java)

## How it works

Plays TitForTat while counting the opponent’s defections during a fixed observation phase. If the opponent defected in more than half of the observed rounds, Tasaki switches to Defect for the rest of the game; otherwise it keeps playing TitForTat.

## Winning tactic

Judge once, commit forever: it collects enough evidence to identify uncooperative opponents and then stops wasting rounds on them, while staying fully cooperative with the nice ones.

## When it's best

Against fields mixing exploiters and cooperators — the verdict distinguishes them cheaply.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 1,558.4 months per matchup (rank 3 of 37)
- **Best opponent:** Upset — only 48 months over 1,000 rounds
- **Worst opponent:** HardMajority — 3,036 months over 1,000 rounds


## Specialties

- A single early defection can condemn an otherwise cooperative opponent; the judgement is permanent.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
