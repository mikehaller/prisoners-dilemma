# The Prisoner's Dilemma — A Plain-Language Introduction

This document explains the Prisoner's Dilemma, one of the most famous
problems in game theory, for readers who are not mathematicians or
computer scientists. No prior knowledge is assumed. It also connects the
problem to the simulation in this repository and to other well-known
struggles that have the same shape.

## The Story

Two suspects are arrested for a robbery. The police have enough
evidence for a minor charge against each of them, but not enough for the
big one. The suspects are taken into separate rooms and cannot
communicate. Each is offered the same deal:

- **Stay silent** (cooperate with your partner): you get a light sentence
  if your partner also stays silent, but a very heavy one if your partner
  confesses and blames you.
- **Confess and betray your partner** (defect): if your partner stays
  silent, you walk free. But if your partner confesses too, you both get
  a moderate sentence.

The catch: whichever you choose, your partner's choice matters — and you
cannot influence it. You must decide while guessing what the other person
will do.

## The Numbers

Let's put numbers on it. Imagine the sentences (in months) look like
this — these are, in fact, the numbers used by the simulation in this
repository:

|                     | Partner stays silent | Partner confesses |
|---------------------|---------------------:|------------------:|
| **You stay silent** |       1 month each   |       12 months   |
| **You confess**     |       0 months (free)|       3 months    |

Read any cell as *"your sentence, given your choice and your partner's
choice."* For example: if you confess and your partner stays silent, you
walk free and your partner serves 12 months. If you both confess, you
each serve 3 months. If you both stay silent, you each serve a single
month for the minor charge.

Notice that the numbers are ordered so that, from your own point of view:

1. Being betrayed while staying loyal is the worst outcome (12 months).
2. Walking free is the best (0 months).
3. Mutual confession is worse than mutual silence (3 vs. 1 month).
4. Confessing while your partner stays silent is best of all (0 months).

## Why It's a "Dilemma"

Here is the puzzle. Think about what *you* should do, whatever you
expect your partner to do:

- **If your partner stays silent:** confessing gets you 0 months instead
  of 1. Confessing is better.
- **If your partner confesses:** confessing gets you 3 months instead of
  12. Confessing is better.

So confessing is better *no matter what your partner does*. Game
theorists call this a **dominant strategy** — a choice that beats every
alternative regardless of the other side's move. A perfectly sensible,
self-interested person should confess.

But now imagine *both* suspects reason this way. Both confess. Both end
up serving 3 months — even though both staying silent would have gotten
them each just 1 month. **Individual rationality leads to a collective
disaster.** That tension — each person doing the "smart" thing and both
ending up worse off — is the dilemma.

The state where both confess is stable in a particular sense: once
there, neither prisoner can do better by unilaterally changing their
mind (confessing instead of staying silent still saves them 9 months).
Game theorists call such a stable stalemate a **Nash equilibrium**, named
after the mathematician John Nash. The striking part is that the
equilibrium is *worse for everyone* than a cooperation outcome that the
prisoners could have reached together — if only they could trust each
other.

## What the Simulation Does

The real world is rarely a one-shot decision. Most situations that look
like the Prisoner's Dilemma repeat: neighbours interact year after year,
companies compete quarter after quarter, nations negotiate again and
again. This repository simulates exactly that: an **iterated**
Prisoner's Dilemma, where the same "game" is played for many rounds and
each player can remember what happened before.

Each **strategy** is a simple rule for choosing between "stay silent"
(cooperate) and "confess" (defect) each round:

- `AlwaysCooperate` stays silent every round, no matter what.
- `AlwaysDefect` confesses every round, no matter what.
- `TitForTat` starts by staying silent, then simply copies whatever the
  partner did last round.
- And dozens more — see the [strategy table in the README](../README.md)
  and the [benchmark results](BENCHMARK.md).

The simulation then lets all these strategies meet each other in
round-robin matchups (and in group tournaments, see
[tournament.md](tournament.md)) and records who accumulates the fewest
months.

### Why repetition changes everything

In a single one-shot game, confessing dominates. But in a repeated game,
today's choice influences tomorrow's behaviour. A strategy can punish
betrayal (by retaliating) and reward loyalty (by cooperating back). This
makes cooperation *strategically viable*: betraying today may win the
round but invites retaliation tomorrow, which costs more than it gained.

The most famous experiment on this question was run by political
scientist **Robert Axelrod** in 1980: he invited experts to submit
Prisoner's Dilemma strategies, ran a round-robin tournament, and found
that the simple `TitForTat` — friendly, forgiving, but never a pushover —
came out on top. Later, more refined strategies (including some in this
repository, like `Punisher` or `APavlov`) can beat it in specific
fields, but Axelrod's core lesson survived: in repeated interactions,
niceness plus firmness usually beats pure selfishness.

## The Same Problem in Disguise

The Prisoner's Dilemma is less a single situation than a *shape* of
situation: many individual decisions, each person best off if others
cooperate while they don't, and a shared outcome that suffers as a
result. You see it everywhere:

- **Arms races.** Two countries are safer if both disarm, but each gains
  by secretly arming while the other disarms — so both arm, and both are
  less safe and poorer than they could have been.
- **Price wars.** Two companies both profit from stable prices, but each
  gains by undercutting the other — so both cut prices and both earn
  less.
- **Overfishing and the commons.** Each fisher gains by catching one
  more fish today, but if everyone does, the fishery collapses and
  everyone loses. (This is closely related to the *tragedy of the
  commons*.)
- **Littering and queue-jumping.** Everyone is slightly better off if
  everyone else keeps things tidy while they don't — but a world where
  everyone behaves that way is worse for everyone.
- **Vaccination.** Each person bears the small cost of a vaccine;
  skipping it while others vaccinate seems smart, but if enough people
  skip, everyone is exposed.
- **Climate agreements.** Each country gains by emitting while others
  cut — so agreements are hard to sustain unless cheating is punished.
- **Studying and group work.** In a group project, each student gains by
  free-riding on the others' work — but if everyone free-rides, the
  project (and everyone's grade) suffers.

The common thread: *the individually tempting choice is betrayal, the
collectively best choice is cooperation, and the trick is making
cooperation survive.*

## Cousins of the Prisoner's Dilemma

Game theory studies many situations with the same "decide without
knowing the other side" structure. A few neighbours worth knowing:

- **Chicken** (also called the Hawk–Dove game): two drivers head toward
  each other; the first to swerve is the "chicken." Worse than mutual
  swerving is a head-on collision, and worse still is *never* swerving.
  Unlike the Prisoner's Dilemma, there is no dominant strategy — the
  best move depends on what you expect the other to do, and each side
  benefits from appearing unpredictable.
- **Stag hunt** (Jean-Jacques Rousseau's example): hunters can cooperate
  to catch a stag (a great meal) or each hunt a rabbit alone (a modest
  meal). Cooperation pays — but only if *everyone* cooperates, so fear
  of being the only cooperator is what breaks it. Here the dilemma is
  not temptation to betray but fear of trusting.
- **The battle of the sexes / coordination games:** two people want to
  spend time together but prefer different activities. There is no
  conflict of interest, only a conflict of *coordination* — any joint
  choice they agree on beats no agreement.
- **Matching pennies:** a pure guessing game — one player wins whenever
  the other's guess is wrong. No cooperation is possible; each side must
  be unpredictable, which is why it connects to cryptography and
  biology (e.g., animals bluffing before fights).
- **The ultimatum game:** one person proposes how to split a sum of
  money; the other can accept or reject — and if they reject, *neither*
  gets anything. Pure self-interest says accept anything; real people
  routinely reject "unfair" offers, punishing betrayal even at a cost to
  themselves. This is one of the classic experiments showing that real
  humans do not behave like the textbook rational player.

## Takeaways

1. **The dilemma is real, not a trick.** In one-shot interactions,
   rational self-interest can reliably produce a worse outcome for
   everyone.
2. **Repetition is the escape hatch.** When interactions continue,
   reputation, retaliation and forgiveness make cooperation a rational
   strategy in its own right.
3. **Simple rules travel far.** A strategy as plain as "copy what you
   did last round" can defeat far more complicated ones — provided it is
   not exploited by opponents who never strike back.
4. **The shape is everywhere.** Arms races, price wars, overfishing,
   vaccine hesitancy, climate accords: whenever individual temptation
   points away from the common good, you are looking at a Prisoner's
   Dilemma in disguise — and the tools above (trust, repeated
   interaction, visible punishment of betrayal) are the same tools
   societies use to solve it.
