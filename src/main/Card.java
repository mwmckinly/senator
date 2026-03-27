package main;

public class Card {
   //: array of suit names
   private final static String[] SUITS = new String[] {
      "Spades",
      "Hearts",
      "Clubs",
      "Diamonds"
   };

   //: array of rank names
   private final static String[] RANKS = new String[] {
      "Ace",
      "Two",
      "Three",
      "Four",
      "Five",
      "Six",
      "Seven",
      "Eight",
      "Nine",
      "Ten",
      "Jack",
      "Queen",
      "King"
   };

   private int suit;
   private int rank;

   public Card(int rank, int suit) {
      //: card suit and rank must be valid
      if (rank > 13 || rank < 1 || suit < 1 || suit > 4) {
         System.out.println("Invalid Card");

         //: default to ace of spades if not
         rank = 1;
         suit = 1;
      }

      this.rank = rank;
      this.suit = suit;
   }


   public int getRankNum() { return this.rank; }
   public int getSuitNum() { return this.suit; }
   
   public String getRankName() { return getRankName(this.rank); }
   public String getSuitName() { return getSuitName(this.suit); }


   @Override
   public String toString() {
      return String.format("%s of %s", getRankName(), this.getSuitName());
   }

   //: checks if cards have the same values
   @Override
   public boolean equals(Object obj) {
      if (this == obj)
         return true;

      if (!(obj instanceof Card))
         return false;

      Card rhs = (Card) obj;

      return rhs.rank == this.rank &&
             rhs.suit == this.suit;
   }

   public final static String getRankName(int rank) { return RANKS[rank - 1]; }
   public final static String getSuitName(int suit) { return SUITS[suit - 1]; }

   //: helper to see which card has the highest value
   public boolean isLargerThan(Card rhs) {
      if (this.getRankNum() > rhs.getRankNum()) {
         return true;
      } else if (this.getRankNum() < rhs.getRankNum()) {
         return false;
      }

      return this.getSuitNum() > rhs.getSuitNum();
   }
}
