package main;


public class BiggestCardAI extends AI {

   //: gets the biggest card in the hand
   @Override
   protected Card playDictator() {
      Card max = this.hand.get(0);

      for (int i = 1; i < this.hand.getSize(); i ++) {
         max = largest(max, this.hand.get(i));
      }

      return max;
   }

   
   //: gets the biggest valid card in the hand
   @Override
   protected Card playSenator() {
      Card max = this.hand.get(0);

      for (int i = 1; i < this.hand.getSize(); i ++) {
         max = largest(max, this.hand.get(i));
      }

      if (!this.law.isCardCompliant(max)) {
         return null;
      }

      return max;
   }

   @Override
   public String toString() {
      return "Biggest Card AI";
   }

   //: my game looks at suits and ranks, so this checks both
   private Card largest(Card lhs, Card rhs) {
      if (lhs == null)
         return rhs;
      if (rhs == null)
         return lhs;

      if (lhs.getRankNum() > rhs.getRankNum()) {
         return lhs;
      } else if (lhs.getRankNum() < rhs.getRankNum()) {
         return rhs;
      }

      return rhs.getSuitNum() > lhs.getSuitNum() 
         ? rhs : lhs;
   }
}
