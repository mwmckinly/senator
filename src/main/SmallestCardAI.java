package main;


public class SmallestCardAI extends AI {


   //: sets the law to the smallest card in its hand
   @Override
   protected Card playDictator() {
      Card min = this.hand.get(0);

      for (int i = 1; i < this.hand.getSize(); i ++) {
         min = smallest(min, this.hand.get(i));
      }

      return min;
   }

   //: plays the smallest valid card when possible
   @Override
   protected Card playSenator() {
      Card min = null;

      for (int i = 0; i < this.hand.getSize(); i ++) {
         Card c = this.hand.get(i);
         
         if (this.law.isCardCompliant(c))
            min = smallest(min, this.hand.get(i));
      }

      return min;
   }

   @Override
   public String toString() {
      return "Smallest Card AI";
   }

   //: the law applies to both suit and rank so this looks at both
   private Card smallest(Card lhs, Card rhs) {
      if (lhs == null)
         return rhs;
      if (rhs == null)
         return lhs;

      if (lhs.getRankNum() < rhs.getRankNum()) {
         return lhs;
      } else if (lhs.getRankNum() > rhs.getRankNum()) {
         return rhs;
      }

      return rhs.getSuitNum() < lhs.getSuitNum() 
         ? rhs : lhs;
   }
}
