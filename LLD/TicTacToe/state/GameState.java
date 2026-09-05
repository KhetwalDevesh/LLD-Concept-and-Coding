package LLD.TicTacToe.state;

import LLD.TicTacToe.Game;
import LLD.TicTacToe.models.Player;

public interface GameState {
    void handleMove(Game game, Player player, int row, int col);
}
