package main;
import java.util.Random;

public class AI {
   private final static Random RAND = new Random();

   //: a player may be a Dictator or a Senator
   public enum Role { Dictator, Senator, }

   //: players have a hand of cards, a role, and must follow a law
   protected Hand hand;
   protected Role role;
   protected Law law;

   @Override
   public String toString() {
      return "Random Card AI";
   }

   public void setRole(Role role) { this.role = role; }
   public void setHand(Hand hand) { this.hand = hand; }
   public void setLaw(Law law) { this.law = law; }

   public Role getRole() { return this.role; }
   public Hand getHand() { return this.hand; }

   //: depending on which role a player is, they would have different actions
   public Card getPlay() {
      switch (this.role) {
         case Dictator: return playDictator();
         case Senator: return playSenator();

         default: return null;
      }
   }

   //: Just in here for passing AITest.java
   public Card getPlay(Hand hand, CardPile pile) {
      this.hand = hand;
      return this. getPlay();
   }

   //: If a dictator, then this is essentially the getPlay method.
   public Law chooseLaw() {
      if (this.role != Role.Dictator) {
         System.out.println("Must be a dictator to set the law.");
         return null;
      }

      Card c = playDictator();

      return RAND.nextBoolean() 
         ? new Law(Law.Type.RANK, c.getRankNum())
         : new Law(Law.Type.SUIT, c.getSuitNum());
   }

   protected Card playDictator() {
      Card[] valids = getRealCards();
      return valids[RAND.nextInt(valids.length)];
   }

   //: choose a random VALID card in the hand,
   //: if there are no valid cards, return null
   protected Card playSenator() {
      int count = 0;

      for (int i = 0; i < hand.getSize(); i ++) {
         if (law.isCardCompliant(hand.get(i)))
            count += 1;
      }

      if (count == 0)
         return null;

      if (count == 1) {
         for (int i = 0; i < hand.getSize(); i ++) {
            if (law.isCardCompliant(hand.get(i)))
               return hand.get(i);
         }
      }

      //: pick a random card from the filtered hand
      Card[] cards = new Card[count];

      int j = 0;
      for (int i = 0; i < hand.getSize(); i ++) {
         if (law.isCardCompliant(hand.get(i)))
            cards[j ++] = hand.get(i);
      }      

      return cards[RAND.nextInt(cards.length)];
   }

   //: helper method for getting non null cards
   protected Card[] getRealCards() {
      int valid = 0;

      for (int i = 0; i < hand.getSize(); i ++) {
         if (hand.get(i) != null)
            valid += 1;
      }

      Card[] cards = new Card[valid];
      int j = 0;

      for (int i = 0; i < hand.getSize(); i ++) {
         if (hand.get(i) != null)
            cards[j ++] = hand.get(i);
      }

      return cards;
   }
}

