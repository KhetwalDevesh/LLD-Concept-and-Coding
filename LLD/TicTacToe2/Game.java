package TicTacToe2;

import java.util.List;
import java.util.Scanner;

import TicTacToe2.enums.GameStatus;
import TicTacToe2.enums.Symbol;
import TicTacToe2.models.Board;
import TicTacToe2.models.Player;
import TicTacToe2.strategy.ColumnWinningStrategy;
import TicTacToe2.strategy.DiagonalWinningStrategy;
import TicTacToe2.strategy.RowWinningStrategy;
import TicTacToe2.strategy.WinningStrategy;

public class Game {
    Board board;
    Player player1;
    Player player2;
    Player currentPlayer;
    Player winner;
    GameStatus status;
    private final List<WinningStrategy>winningStrategies;

    public Game(Board board, Player player1, Player player2){
        this.board = board;
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
        this.status = GameStatus.NOT_STARTED;
        this.winningStrategies = List.of(new RowWinningStrategy(), new ColumnWinningStrategy(), new DiagonalWinningStrategy());
    }

    public void playGame(){
        this.status = GameStatus.IN_PROGRESS;
        while(status==GameStatus.IN_PROGRESS){
        board.printBoard();
        System.out.println(currentPlayer.getName() + " " + currentPlayer.getSymbol() + " " + ": Enter row, col : ");
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine().trim();
        String[] values = input.split(",");
          if(values.length != 2){
                System.out.println("Invalid input: please enter row, col");
                continue;
            }
        int row = Integer.parseInt(values[0]);
        int col = Integer.parseInt(values[1]);
        if(board.getCell(row, col).getSymbol()!=Symbol.EMPTY){
            System.err.println("Cell already filled, try another empty cell");
            continue;
        }
        makeMove(row, col);
        checkWinner();
        if(board.isFull()){
            break;
        }
        switchPlayer();
        }
        if(winner==null){
            board.printBoard();
            System.out.println("Game drawn");
        } else {
            board.printBoard();
            System.out.println(winner.getName() + ", " + winner.getSymbol() + " won the game");
        }
    }

    public void makeMove(int row, int col){
        board.getCell(row,col).setSymbol(currentPlayer.getSymbol());
    }

    public void switchPlayer(){
        currentPlayer = currentPlayer == player1 ? player2 : player1;
    }

    public void checkWinner(){
        for(WinningStrategy strategy: winningStrategies){
            if(strategy.isWinner(board, currentPlayer.getSymbol())){
                status = GameStatus.FINISHED;
                winner = currentPlayer;
                break;
            }
        }
    }
}
