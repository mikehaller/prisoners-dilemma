# RemorsefulProber

Probes like the Naive Prober but feels remorse when punished.

- **Also known as:** RP
- **Family:** probing
- **Source:** [`RemorsefulProberPrisoner.java`](../../src/main/java/de/mhaller/pd/RemorsefulProberPrisoner.java)

## How it works

Like Joss (Naive Prober) it occasionally defects with a small probability while the opponent cooperates. But when such a probe is answered with a defection, it tries to break the ensuing series of mutual defection by cooperating for two rounds.

## Winning tactic

Repair-oriented probing: it harvests occasional temptations but invests in repairing the relationship when its sting backfires, instead of locking into a retaliation spiral.

## When it's best

Against retaliators that would otherwise punish every probe.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,966.1 months per matchup (rank 24 of 37)
- **Best opponent:** AlwaysCooperate — only 926 months over 1,000 rounds
- **Worst opponent:** HardMajority — 6,099 months over 1,000 rounds


## Specialties

- Non-deterministic by default; set -Dpd.seed for reproducible behaviour.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
