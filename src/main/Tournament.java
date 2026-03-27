package main;


public class Tournament {
   public static void main(String[] args) {

      String[] names = new String[] {
         "random",
         "smallest",
         "biggest",
      };

      String[] messages = new String[9];
      int c = 0;

      //: loop over and play every combination of players
      for (int i = 0; i < 3; i ++) {
         for (int j = 0; j < 3; j ++) {
            AI p1 = newPlayer(i);
            AI p2 = newPlayer(j);

            CardGameMatch matchup = new CardGameMatch(p1, p2);

            messages[c ++] = "[ " + names[i] + " vs. " + names[j] + " ]: " + matchup.winRate(1000) + "%";
         }
      }


      System.out.println("==================================");
      for (int i = 0; i < c; i ++) {
         System.out.println(messages[i]);
      }
   }

   //: create new instances of each ai agent
   private static AI newPlayer(int type) {
      switch (type) {
         case 0: return new AI();
         case 1: return new SmallestCardAI();
         case 2: return new BiggestCardAI();
         default: return new AI();
      }
   }
}
