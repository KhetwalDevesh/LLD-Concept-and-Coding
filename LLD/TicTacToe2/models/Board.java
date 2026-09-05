package TicTacToe2.models;

import TicTacToe2.enums.Symbol;

public class Board {
    private int size;
    private final Cell[][] board;

    public Board(int size){
        this.size = size;
        this.board = new Cell[size][size];
        initializeBoard();
    }

    public void initializeBoard(){
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                board[i][j] = new Cell(Symbol.EMPTY);
            }
        }
    }

    public int getSize(){
        return size;
    }

    public Cell getCell(int row, int col){
        return board[row][col];
    }

    public boolean isFull(){
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(board[i][j].getSymbol()==Symbol.EMPTY){
                    return false;
                }
            }
        }
        return true;
    }

    public void printBoard(){
        System.out.println("inside printBoard");
        for(int i=0;i<size;i++){
            System.out.print("| ");
            for(int j=0;j<size;j++){
                System.out.print(board[i][j].getSymbol().getChar() + " | ");
            }
            System.out.println();
        }
    }
}
