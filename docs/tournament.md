# Prisoner's Dilemma Tournament Specification

Rules for group-based iterated Prisoner's Dilemma tournaments. Rule IDs
(e.g. **1.1**, **2.1**) are stable references used throughout the
implementation.

## 1. Registration and Group Composition

1. **1.1** Prisoners register for the tournament in groups of at least 2
   and at most 5 prisoners.
2. **1.2** Each prisoner remains in the same group for the entire
   duration of the tournament.
3. **1.3** Each prisoner must register a single strategy at sign-up and
   cannot change that strategy during the tournament.
4. **1.4** A group may combine any strategies across its members,
   including duplicates.

## 2. Tournament Length and Rounds

1. **2.1** A tournament consists of *y* rounds, where *y* equals the
   number of registered groups minus 1.
2. **2.2** Each round consists of *x* pairwise games among currently
   active prisoners, sized so that every eligible cross-group pairing is
   played.

## 3. Matchmaking and Eligibility

1. **3.1** Prisoners are benchmarked exclusively against prisoners from
   other groups; intra-group matches are prohibited.
2. **3.2** Under the *No Self Play* modifier, a prisoner does not play
   against themselves (already implied by cross-group play). Under the
   *Same-Strategy Exclusion* variant, a prisoner also does not play
   against any opponent using the same strategy.
3. **3.3** All games are played in pairs.

## 4. Game Mechanics and Payoffs

1. **4.1** A standard game lasts 200 iterations, unless modified by
   *Unknown Endgame*, in which case the actual stopping point varies
   slightly around 200 (for example, 198, 200, or 203) and is hidden
   from the prisoners.
2. **4.2** In each iteration, both prisoners simultaneously choose to
   cooperate or defect, receiving points according to the payoff matrix.
3. **4.3** After all iterations finish, the prisoner with the higher
   payoff-matrix total wins the game.

## 5. Memory

1. **5.1** Within a game, each prisoner retains a memory of all
   completed iterations in that game, recording both their own move and
   their opponent's move.
2. **5.2** Under the *Noise* modifier, memory records the effective
   (post-flip) moves rather than the prisoner's originally intended
   move.

## 6. Scoring and Rankings

1. **6.1** Individual prisoners are ranked by their average
   payoff-matrix score per game played.
2. **6.2** Groups are scored by the average score of their active
   prisoners (computed from each prisoner's average score per game, or
   equivalent per-prisoner normalization so group sizes 2 through 5
   remain comparable).
3. **6.3** At the end of the tournament, the top three individual
   prisoners (*Top 1*, *Top 2*, and *Top 3*) are recognized alongside
   the tournament winner.

## 7. Elimination and Winning Condition

1. **7.1** Under the *Evolutionary Elimination* modifier, group scores
   reset to zero at the start of every round, and the lowest-scoring
   group at the end of the round is eliminated.
2. **7.2** Prisoners belonging to an eliminated group become inactive
   and take no part in subsequent rounds.
3. **7.3** The tournament winner is determined by group survival through
   the final round and highest final group score.

## 8. Tie-Breakers

1. **8.1** Any tie affecting elimination, podium placement, or overall
   victory is resolved by sudden death (additional tie-breaking
   games/iterations under the active modifiers until a separation
   occurs).

## 9. Optional Modifiers

1. **9.1** *Unknown Endgame*: hides the exact final iteration around the
   200-iteration baseline.
2. **9.2** *Evolutionary Elimination*: removes the lowest-scoring group
   after each round using reset per-round scores.
3. **9.3** *Noise*: applies a synthetic execution error (for example, a
   5% flip chance) logged by the organizer, with effective moves written
   to memory.
4. **9.4** *No Self Play* (and *Same-Strategy Exclusion* variant):
   prevents self-matches, or optionally blocks matchups between
   identical strategies.
