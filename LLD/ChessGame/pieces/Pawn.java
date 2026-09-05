package ChessGame.pieces;

import ChessGame.enums.Color;
import ChessGame.models.Board;
import ChessGame.models.Cell;

public class Pawn extends Piece {
    public Pawn(Color color){
        super(color);
    }

    @Override
    public boolean canMove(Board board, Cell from, Cell to){
        int rowDiff = to.getRow() - from.getRow();
        int colDiff = Math.abs(to.getCol() - from.getCol());
        if(colDiff == 0 && (rowDiff == 1 || rowDiff == 2) && to.getRow() > from.getRow() && board.getPiece(to.getRow(), to.getCol())!=null){
            return true;
        }
        if(colDiff == 0 && (rowDiff == -1 || rowDiff == -2) && to.getRow() < from.getRow() && board.getPiece(to.getRow(), to.getCol())!=null){
            return true;
        }
        if(colDiff == 1 && rowDiff == 1 && to.getRow() > from.getRow() && board.getPiece(to.getRow(), to.getCol()) != null){
            return true;
        }
        if(colDiff == 1 && rowDiff == -1 && to.getRow() < from.getRow() && board.getPiece(to.getRow(), to.getCol()) != null){
            return true;
        }
        return false;
    }
}
