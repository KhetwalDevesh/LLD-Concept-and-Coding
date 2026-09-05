package ChessGame.pieces;

import ChessGame.enums.Color;
import ChessGame.models.Board;
import ChessGame.models.Cell;

public abstract class Piece {
    private final Color color;
    public Piece(Color color){
        this.color = color;
    }
    public abstract boolean canMove(Board board, Cell from, Cell to);
    public Color getColor(){
        return color;
    }
}
