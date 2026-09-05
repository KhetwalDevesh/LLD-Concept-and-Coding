package LLD.TicTacToe.state;

import LLD.TicTacToe.Game;
import LLD.TicTacToe.exceptions.InvalidMoveException;
import LLD.TicTacToe.models.Player;

public class WinnerState implements GameState {
    @Override
    public void handleMove(Game game, Player player, int row, int col){
        throw new InvalidMoveException("Game is already over. " + game.getWinner().getName() + " has won");
    }
}
