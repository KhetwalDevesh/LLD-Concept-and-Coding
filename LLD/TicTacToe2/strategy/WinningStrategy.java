package TicTacToe2.strategy;

import TicTacToe2.enums.Symbol;
import TicTacToe2.models.Board;

public abstract class WinningStrategy {
    public abstract boolean isWinner(Board board, Symbol symbol);
}
