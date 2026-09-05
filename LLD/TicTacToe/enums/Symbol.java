package LLD.TicTacToe.enums;

public enum Symbol {
    X('X'),
    O('0'),
    EMPTY('_');

    private final char symbol;

    Symbol(char symbol){
        this.symbol = symbol;
    }

    public char getChar(){
        return this.symbol;
    }
}
