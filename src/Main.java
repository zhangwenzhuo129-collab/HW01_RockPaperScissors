import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Player A enter move (R/P/S): ");
        String playerA = input.nextLine();

        System.out.print("Player B enter move (R/P/S): ");
        String playerB = input.nextLine();

        if(playerA.equalsIgnoreCase("R") && playerB.equalsIgnoreCase("S")){
            System.out.println("Rock breaks Scissors. Player A wins!");
        }
        else if(playerA.equalsIgnoreCase("S") && playerB.equalsIgnoreCase("R")){
            System.out.println("Rock breaks Scissors. Player B wins!");
        }
        else if(playerA.equalsIgnoreCase("P") && playerB.equalsIgnoreCase("R")){
            System.out.println("Paper covers Rock. Player A wins!");
        }
        else if(playerA.equalsIgnoreCase("R") && playerB.equalsIgnoreCase("P")){
            System.out.println("Paper covers Rock. Player B wins!");
        }
        else if(playerA.equalsIgnoreCase("S") && playerB.equalsIgnoreCase("P")){
            System.out.println("Scissors cuts Paper. Player A wins!");
        }
        else if(playerA.equalsIgnoreCase("P") && playerB.equalsIgnoreCase("S")){
            System.out.println("Scissors cuts Paper. Player B wins!");
        }
        else{
            System.out.println(playerA + " vs " + playerB + " it's a Tie!");
        }

    }
}