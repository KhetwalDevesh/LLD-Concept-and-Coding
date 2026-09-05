package LLD.TicTacToe.strategy;

import LLD.TicTacToe.models.Board;
import LLD.TicTacToe.models.Player;

public class DiagonalWinningStrategy implements WinningStrategy{
    @Override
    public boolean checkWinner(Board board, Player player){
        // check main diagonal
        boolean isWin = true;
        for(int row=0;row<board.getSize();row++){
            if(board.getCell(row, row).getSymbol() != player.getSymbol()){
                isWin = false;
                break;
            }
        }
        if(isWin){
            return true;
        }
        isWin = true;
        // check anti diagonal
        for(int row=0;row<board.getSize();row++){
            if(board.getCell(row, board.getSize()-row-1).getSymbol() != player.getSymbol()){
                isWin = false;
                break;
            }
        }
        if(isWin){
            return true;
        }
        return false;
    }
}
