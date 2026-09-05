package TicTacToe2.strategy;

import TicTacToe2.enums.Symbol;
import TicTacToe2.models.Board;

public class DiagonalWinningStrategy extends WinningStrategy {
    public boolean isWinner(Board board, Symbol symbol){
        //check top-left to bottom-right diagonal
        boolean winner = true;
        int n = board.getSize();
        for(int i=0;i<n;i++){
            if(board.getCell(i, i).getSymbol()!=symbol){
                winner = false;
            }
        }
        if(winner == true)return true;
        winner = true;
        for(int i=0;i<board.getSize();i++){
            if(board.getCell(i, n-1-i).getSymbol()!=symbol){
                winner = false;
            }
        }
        return winner;
    }
}
