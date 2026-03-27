# Senator

## Overview
Senator is a game played with a standard 52 card deck of cards.
Each round, one player is a dictator and sets the law for the other
players (senators) to follow. You must comply or forfit a card to
the dictator, though if the dictator gets too greedy and more than 50%
of the players lose, the dictator is overthrown.

The senator who played the highest value compliant card takes the pot of
played cards and becomes the dictator for the next round.

You win by either being the last player with cards or winning ten rounds.

## Setup
1. Shuffle the deck of cards
2. Deal each player 5 cards
3. The player to the right of the dealer becomes the first dictator
4. after players get their cards, they do not draw any more
   those are their cards for the rest of the game unless they
   win a round or are donated any.

## Card Values
Ranks go from low to high:
1 (Ace), 2, 3, 4, 5, 6, 7, 8, 9, 10, 11 (Jack), 12 (Queen), 13 (King)

Suits also have value in the order:
Spades (1), Diamonds (2), Clubs (3), Hearts (4)

When comparing two cards, the rank comes first, then if they are the same
look at the suit value.

## GamePlay

Each rounds goes like this:
1. The dictator declares the law
   This can be something like "6 or higher" or "diamonds or better"
   Every player must then play a card that complies with the law.
   (A card is compliant if it meets or exceeds the laws requirements)

2. In the same order each time (from left to right from the dealer) Each 
   senator plays a compliant card face down in the pot If a player has no 
   compliant cards, the must donate a random card to the dictator

3. After every senator has gone, the cards are revealed and
   whoever played the highest card keeps the pot

4. If less than 50% of senators had compliant cards, then the dictator
   is overthrown and each senator gains a point.

5. If no players were compliant, then the player with the most amount of
   points wins that round.

7. Once a winner is found, they become the diictator and begin the next round


## Winning
The first player to win 10 points wins the game, but if players run out
of cards before that threshhold is reached, then the player with the most
amount of points wins.

### AI Engines:

 - Random AI:
   - Senator: Selects a random valid card from the hand
   - Dictator: Selects a random card from the hand

 - Smallest Card:
   - Senator: Selects the smallest valid card from the hand
   - Dictator: Selects the smallest card from the hand

 - Biggest Card:
   - Senator: Selects the biggest valid card from the hand
   - Dictator: Selects the biggest card from the hand


