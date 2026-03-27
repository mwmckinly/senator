package main;


import java.util.Random;


public class CardGameMatch {
   private final static Random rand = new Random();

   //: list of all players + their scores (paralell lists)
   private AI[] players;
   private int[] scores;

   //: the references for the senators and dictator
   private AI[] senators;
   private AI dictator;

   private Deck deck = new Deck();


   //: creates a new player array + sets up the scores
   public CardGameMatch(AI p1, AI p2) {
      this.players = new AI[] { p1, p2 };
      resetScores(this.players.length);
      this.deck = new Deck();
   }

   //: play x amount of games and keep track 
   //: of how many times player1 won
   public double winRate(int rounds) {
      double winRate = 0;

      for (int i = 0; i < rounds; i ++) {
         if (playGame())
            winRate += 1;
      }

      return winRate / rounds;
   }

   //: sets up the envirnment + keeps game going until 
   //: one player has won 10 rounds
   public boolean playGame() {
      this.deck = new Deck();

      resetScores(players.length); 

      for (int i = 0; i < this.players.length; i ++) {
         this.players[i].setHand(new Hand(deck, 5));
      }

      //: in the first round, the dictator will be player 1
      int dict_idx = 0;

      //: while nobody has 10 wins, keep playing
      while (getWinner() == -1) {
         this.setupRound(dict_idx);
         int winner_idx = playRound();

         //: must ensure all players have enough cards to play
         int loser = checkHands();
         if (loser != -1)
            return mostWins() == 0; //: check if player 1 has the most wins

         if (winner_idx != -1) {
            scores[winner_idx] += 1;
            dict_idx = winner_idx;
         } else {
   
            //: if no body won, then pick a new random dictator
            int newDict;
            
            do { newDict = rand.nextInt(this.players.length); } 
            while (newDict == dict_idx);

            dict_idx = newDict;
         }
      }

      return 0 == getWinner();
   }

   //: Each player takes turns playing their cards 
   private int playRound() {
      //: dicatator sets the law for the senators to follow
      Law law = dictator.chooseLaw();
      System.out.println("Dictator sets the law: " + law.toString());

      //: the winners pot of cards
      Card[] center = new Card[senators.length]; 
      int centerCount = 0;

      //: tracking of who won, and how many people lost
      int winnerIdx = -1;
      Card bestCard = null;
      int loserCount = 0;


      for (int i = 0; i < senators.length; i ++) {
         AI senator = senators[i];
         senator.setLaw(law);
         Card card = senator.getPlay();
         
         //: senator must hae a valid card in order to stay in the round
         if (card == null || !law.isCardCompliant(card)) {
            senator.hand.donate(dictator.hand);
            loserCount += 1;
            continue;
         }

         center[centerCount++] = card;
         senator.hand.remCard(card);

         //: checks to see if you had the highest card
         if (winnerIdx == -1 || card.isLargerThan(bestCard)) {
            winnerIdx = findPlayer(senator);
            bestCard = card;
         }
      }


      //: dicator cannot be too greedy -- if they are, then they are overthrown
      if (loserCount > players.length / 2) {
         System.out.println("Dictator Lost, and has been overthrown!");

         for (int i = 0; i < players.length; i ++) {
            if (players[i] == dictator)
               continue;

            scores[i] += 1;
         }

         return -1;
      }

      if (winnerIdx == -1)
         return -1;

      //: find out winner + give them the extra cards
      System.out.println(players[winnerIdx] + " won, by playing a " + bestCard + "!");

      for (int i = 0; i < centerCount; i ++) {
         players[winnerIdx].hand.addCard(center[i]);
      }

      return winnerIdx;
   }

   //: given a winning senator, find their index in the 
   //: player array for score updating 
   private int findPlayer(AI player) {
      for (int i = 0; i < players.length; i ++) {
         if (players[i] == player) return i;
      }

      return -1;
   }

   //: resets scores of all players
   private void resetScores(int size) {
      this.scores = new int[size];
   }

   //: sets the dictator + all senators
   private void setupRound(int dict_idx) {
      this.senators = new AI[players.length - 1];
      int s = 0;

      for (int i = 0; i < this.players.length; i ++) {
         if (i == dict_idx) {
            this.players[i].setRole(AI.Role.Dictator);
            this.dictator = this.players[i];
            System.out.println("Dictator set: " + this.dictator + " role: " + this.dictator.getRole());
         } else {
            this.players[i].setRole(AI.Role.Senator);
            this.senators[s ++] = this.players[i];
         }
      }
   }

   //: finds the first player with 10 points
   private int getWinner() {
      for (int i = 0; i < this.scores.length; i ++) {
         if (this.scores[i] >= 10) return i;
      }

      return -1;
   }

   //: finds if any players are out of cards
   private int checkHands() {
      for (int i = 0; i < players.length; i ++) {
         if (players[i].hand.isEmpty())
            return i;
      }

      return -1;
   }

   //: when the game ends early, the player 
   // with the highest score wins
   private int mostWins() {
      int max = scores[0];
      int idx = 0;

      for (int i = 1; i < scores.length; i ++) {
         if (scores[i] > max) {
            max = scores[i];
            idx = i;
         }
      }

      return idx;
   }
}

