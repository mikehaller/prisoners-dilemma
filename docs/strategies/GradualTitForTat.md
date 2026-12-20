# GradualTitForTat

Tit for Tat whose retaliation is gradual instead of immediate and permanent.

- **Also known as:** GrdTFT, Gradual
- **Family:** reactive
- **Source:** [`GradualTitForTatPrisoner.java`](../../src/main/java/de/mhaller/pd/GradualTitForTatPrisoner.java)

## How it works

Answers a first betrayal with a single defection; if the opponent keeps defecting, the string of punishing defections grows. After a string has been served, it apologises by cooperating again, giving the opponent a chance to return to cooperation.

## Winning tactic

Proportional, escalating-but-recoverable punishment: the message is "I will keep matching your aggression, but I always offer a way back", which noise-tolerant opponents can actually hear.

## When it's best

In noisy environments and against opponents that escalate temporarily.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 1,998.5 months per matchup (rank 7 of 37)
- **Best opponent:** TitForTat — only 1,000 months over 1,000 rounds
- **Worst opponent:** PerKind — 5,007 months over 1,000 rounds


## Specialties

- Two differences from plain TFT: the retaliation string grows with each further defection, and it ends with an apology instead of waiting for the opponent to move first.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
