package TicTacToe2;

import TicTacToe2.enums.Symbol;
import TicTacToe2.models.Board;
import TicTacToe2.models.Player;

public class TicTacToe2Demo {
    // Game
    //   - Board
    //        - Cell
    //            - Symbol (O or X or N)
    //.  - Player1, Player2
    //   - Player
    //       - name
    //       - Symbol
    //   - Winner
    //   - GameStatus
    //   - currentPlayer
    //   + takeTurn
    //   + checkWinner => StrategyPattern
    //.  + startGame
    public static void main(String args[]){
        Board board = new Board(3);
        Player player1 = new Player("Player1", Symbol.O);
        Player player2 = new Player("Player2", Symbol.X);
        Game game = new Game(board, player1, player2);
        game.playGame();
    }
}
