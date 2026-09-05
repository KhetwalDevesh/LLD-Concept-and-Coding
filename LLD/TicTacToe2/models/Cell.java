package TicTacToe2.models;

import TicTacToe2.enums.Symbol;

public class Cell {
    private Symbol symbol;
    public Cell(Symbol symbol){
        this.symbol = symbol;
    }

    public boolean isEmpty(){
        return this.symbol == Symbol.EMPTY;
    }

    public void setSymbol(Symbol symbol){
        this.symbol = symbol;
    }

    public Symbol getSymbol(){
        return this.symbol;
    }
}
