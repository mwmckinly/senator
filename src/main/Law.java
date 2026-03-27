package main;


public class Law {

   //: Laws can apply to a rank or a suit, not both
   public enum Type { RANK, SUIT }

   //: level is just the integer threshhold for cards to comply with
   private int level;
   private Type type;

   public Law(Type type, int level) {
      this.level = level;
      this.type = type;
   }

   //: checks if a card follows the law or not
   public boolean isCardCompliant(Card card) {
      if (card == null)
         return false;

      switch (this.type) {
         case RANK: return card.getRankNum() >= this.level;
         case SUIT: return card.getSuitNum() >= this.level;
         default: return false;
      }
   }

   public Type getType() { return this.type; }
   public int getLevel() { return this.level; }

   @Override
   public String toString() {
      return this.type == Type.RANK
         ? "Higher than a " + Card.getRankName(this.level)
         : "Better than " + Card.getSuitName(this.level);
   }
}
