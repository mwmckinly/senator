package main;


import java.util.Random;

public class Deck {
   //: needed to shuffle the deck
   private static final Random RAND = new Random();

   //: stores cards, number remaining 
   private Card[] cards;
   private int remaining;

   public Deck() {
      this.cards = new Card[52];
      this.remaining = 52;

      //: fills the deck with cards
      for (int i = 0; i < this.cards.length; i ++) {
         int suit = i / 13;
         int rank = i % 13;

         this.cards[i] = new Card(rank + 1, suit + 1);
      }

      this.shuffle();
   }

   //: shuffles the deck by swapping cards randomly
   public void shuffle() {
      for (int i = this.cards.length - 1; i > 0; i --) {
         int j = RAND.nextInt(i + 1);

         Card swap = this.cards[i];
         this.cards[i] = this.cards[j];
         this.cards[j] = swap;
      }

      this.remaining = this.cards.length;
   }

   public int cardsRemaining() { return this.remaining; }
   public boolean isEmpty() { return this.remaining == 0; }

   //: returns card at index `remaining` then decrements `remaining`
   public Card draw() {
      if (this.isEmpty())
         this.shuffle();

      this.remaining -= 1;
      
      return this.cards[this.remaining];
   }
}
