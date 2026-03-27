package main;


import java.util.Random;

public class Hand {
   private final static Random RAND = new Random();

   //: the cards in the hand, the amount of cards, 
   //: and a reference the the parent Deck
   private Card[] cards;
   private int size;
   private Deck deck;

   public Hand(Deck deck, int size) {
      this.deck = deck;
      this.size = size;
      this.cards = new Card[size];

      //: draws cards from the deck based on the specified size
      for (int i = 0; i < size; i ++)
         this.cards[i] = deck.draw();
   }

   
   public int getSize() { return this.size; }

   //: ensures valid indexing + returns card at specified index
   public Card get(int index) {
      if (index < 0 || index >= this.size) {
         System.out.println("Invalid hand index!");
         return this.cards[0];
      }

      return this.cards[index];
   }

   //: replaces a specified card if present with a new one
   //: if the card was not found, returns false, otherwise returns true
   public boolean remove(Card card) {
      if (card == null)
         return false;

      for (int i = 0; i < this.size; i ++) {
         Card c = this.cards[i];

         if (c.equals(card)) {
            cards[i] = deck.draw();
            return true;
         }
      }

      return false;
   }

   //: adds a card to the hand
   public void addCard(Card c) {
      this.size += 1;

      Card[] hand = new Card[this.size];

      for (int i = 0; i < this.size - 1; i ++) {
         hand[i] = this.cards[i];
      }

      hand[this.size - 1] = c;

      this.cards = hand;
   }

   //: takes a card to the hand
   public void remCard(Card c) {
      if (c == null)
         return;

      for (int i = 0; i < this.size; i ++) {
         if (this.cards[i].equals(c)) {
            for (int j = i; j < this.size - 1; j ++) {
               this.cards[j] = this.cards[j + 1];
            }
            this.cards[--this.size] = null;
            return;
         }
      }
   }

   //: takes a card from the current hand, and adds to another hand
   public void donate(Hand hand) {


      Card card = this.cards[RAND.nextInt(this.size)];

      this.remCard(card);
      hand.addCard(card);
   }

   //: returns if the hand is empty
   public boolean isEmpty() { return this.size == 0; }
}
