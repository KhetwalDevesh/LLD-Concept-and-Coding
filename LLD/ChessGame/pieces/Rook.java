package ChessGame.pieces;

import ChessGame.enums.Color;
import ChessGame.models.Board;
import ChessGame.models.Cell;

public class Rook extends Piece {
    public Rook(Color color){
        super(color);
    }

    @Override
    public boolean canMove(Board board, Cell from, Cell to){
        return (from.getRow() == to.getRow() || from.getCol() == to.getCol());
    }
}
