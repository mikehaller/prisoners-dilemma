# GenerousTitForTat

Tit for Tat that forgives with a payoff-derived probability.

- **Also known as:** GTFT, R(1,1,g)
- **Family:** reactive
- **Source:** [`GenerousTitForTatPrisoner.java`](../../src/main/java/de/mhaller/pd/GenerousTitForTatPrisoner.java)

## How it works

Like TitForTat, but after being defected against it cooperates again with probability g instead of retaliating immediately. The forgiveness is not arbitrary: following the standard construction g = min(1 − (T−R)/(R−S), (R−P)/(T−P)), which for this game’s months-based payoffs yields g = 2/3.

## Winning tactic

Breaks retaliation spirals: a generous TFT keeps the relationship alive through noise and one-off betrayals, where plain TFT would escalate.

## When it's best

In noisy games and against opponents prone to occasional betrayals.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 3,173.3 months per matchup (rank 27 of 37)
- **Best opponent:** AdaptiveTitForTat — only 1,000 months over 1,000 rounds
- **Worst opponent:** Handshake — 8,928 months over 1,000 rounds


## Specialties

- Its generosity is also exploitable: patient defectors learn that betraying eventually pays.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
