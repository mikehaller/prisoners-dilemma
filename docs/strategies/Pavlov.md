# Pavlov

Repeats its own move when the round "went well", switches when it "went badly".

- **Also known as:** Win-Stay, Lose-Shift
- **Family:** reactive
- **Source:** [`PavlovPrisoner.java`](../../src/main/java/de/mhaller/pd/PavlovPrisoner.java)

## How it works

Cooperates first. Afterwards it repeats its last move if that move matched the opponent’s (both cooperated or both defected) and switches otherwise.

## Winning tactic

Exploits oscillating and pattern-bound opponents: whenever the opponent’s behaviour is predictable, Pavlov steers the game towards the outcome favourable to itself. Its switch-on-mismatch rule also lets it escape mutual-defection traps that TFT gets stuck in.

## When it's best

Against opponents with exploitable rhythm, and in noisy games where TFT’s mirror rule amplifies single mistakes.

## Benchmark performance

All figures from the repository benchmark: seed 42, 1,000 rounds per
matchup, every ordered pair of the 37 benchmarked strategies. Average
months are the first prisoner's accumulated jail time across all 37
matchups (self-play included).

- **Average:** 2,949.5 months per matchup (rank 23 of 37)
- **Best opponent:** Adaptive — only 48 months over 1,000 rounds
- **Worst opponent:** AlwaysDefect — 7,500 months over 1,000 rounds


## Specialties

- Also known as Tit-for-Tat-Tits-for-Tats.
- Can learn to cooperate with cooperative opponents but is punished by unconditional defectors.

---

Part of the [strategy index](README.md) — see also the
[benchmark methodology](../BENCHMARK.md) and the
[plain-language introduction](../prisoners-dilemma.md).
