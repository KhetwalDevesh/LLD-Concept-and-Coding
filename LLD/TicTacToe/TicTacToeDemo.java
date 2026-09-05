package LLD.TicTacToe;

import java.util.Scanner;

import LLD.TicTacToe.enums.Symbol;
import LLD.TicTacToe.models.Player;
import LLD.TicTacToe.observers.Scoreboard;

public class TicTacToeDemo {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Scoreboard scoreboard = new Scoreboard();
        System.out.println("==============================");
        System.out.println("TIC TAC TOE GAME ||");
        System.out.println("==============================");
        // Create 2 players
        Player player1 = new Player("Player1", Symbol.X);
        Player player2 = new Player("Player2", Symbol.O);
        // Game loop - play multiple rounds
        boolean playAgain = true;
        while (playAgain) {
        Game game = new Game(player1, player2);
        game.addObserver(scoreboard);
        System.out.printf("%nGame started: %s (X) vs %s (O)%n", player1.getName(), player2.getName());
        // Interactive  game - players enter moves via keyboard
        game.startGame(scanner);
        // Show scoreboard
        scoreboard.printScores();
        // Ask to play again
        System.out.print("Play again? (y/n): ");
        String answer = scanner.nextLine().trim().toLowerCase();
        playAgain = answer.equals("y") || answer.equals("yes");
        System.out.println();
        }
        System.out.println("Thanks for playing! Final Scoreboard:");
        scoreboard.printScores();
    }
}
