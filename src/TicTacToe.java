import java.util.*;

public class TicTacToe {
    public void main(){
        try {

            System.out.println("Tic-Tac-Toe: ");
            Scanner scn = new Scanner(System.in);

            String[] ary = new String[9];

            for (int i = 0; i < ary.length; i++) {
                ary[0] = String.valueOf(i + 1);
            }


            System.out.println("Please select a symbol out of X or O, & note that x has the first has to move.\nOnce you picked up the symbol you can't change it later");

            System.out.print("Please select a player(symbol): ");
            char playerOne = scn.next().charAt(0);
            System.out.println("playerOne selected symboled is: "+playerOne);
            if (!(playerOne == 'X' || playerOne == 'O')){
                throw new RuntimeException("Please Select the Correct Symbol");
            }

            System.out.print("Please select a player(symbol): ");
            char playerTwo = scn.next().charAt(0);
            System.out.println("playerTwo selected symboled is: "+playerTwo);
            if(playerTwo == playerOne){
                throw new RuntimeException("Please Select Different symbol");
            }
            if (!(playerTwo == 'X' || playerTwo == 'O')){
                throw new RuntimeException("Please Select the Correct Symbol");
            }



            switch (playerOne){
                
            }





            scn.close();
        } catch (Exception e) {
            System.out.println("Error "+e);
        }
    }
}
