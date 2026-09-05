package TicTacToe2.strategy;

import TicTacToe2.enums.Symbol;
import TicTacToe2.models.Board;

public class RowWinningStrategy extends WinningStrategy{
    public boolean isWinner(Board board, Symbol symbol){
        for(int i=0;i<board.getSize();i++){
            boolean winner = true;
            for(int j=0;j<board.getSize();j++){
                if(board.getCell(i,j).getSymbol()!=symbol){
                    winner = false;
                    break;
                }
            }
            if(winner==true){
                return true;
            }
        }
        return false;
    }
}
