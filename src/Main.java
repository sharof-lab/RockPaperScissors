import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char playerA;
        char playerB;

        do {
            System.out.print("Player A, enter your move (R, P, S): ");
            playerA = scanner.next().toUpperCase().charAt(0);
        } while (playerA != 'R' && playerA != 'P' && playerA != 'S');

        do {
            System.out.print("Player B, enter your move (R, P, S): ");
            playerB = scanner.next().toUpperCase().charAt(0);
        } while (playerB != 'R' && playerB != 'P' && playerB != 'S');

        System.out.println("Player A chose: " + playerA);
        System.out.println("Player B chose: " + playerB);

        if (playerA == playerB) {
            System.out.println("It's a tie!");
        } else if ((playerA == 'R' && playerB == 'S') || (playerB == 'R' && playerA == 'S')) {
            System.out.println("Rock breaks Scissors");
            System.out.println(playerA == 'R' ? "Player A wins!" : "Player B wins!");
        } else if ((playerA == 'P' && playerB == 'R') || (playerB == 'P' && playerA == 'R')) {
            System.out.println("Paper covers Rock");
            System.out.println(playerA == 'P' ? "Player A wins!" : "Player B wins!");
        } else if ((playerA == 'S' && playerB == 'P') || (playerB == 'S' && playerA == 'P')) {
            System.out.println("Scissors cuts Paper");
            System.out.println(playerA == 'S' ? "Player A wins!" : "Player B wins!");
        }
        scanner.close();
    }
}
