package LLD.TicTacToe;

import java.util.List;
import java.util.Scanner;

import LLD.TicTacToe.enums.GameStatus;
import LLD.TicTacToe.exceptions.InvalidMoveException;
import LLD.TicTacToe.models.Board;
import LLD.TicTacToe.models.Player;
import LLD.TicTacToe.observers.GameSubject;
import LLD.TicTacToe.state.GameState;
import LLD.TicTacToe.state.InProgressState;
import LLD.TicTacToe.strategy.ColumnWinningStrategy;
import LLD.TicTacToe.strategy.DiagonalWinningStrategy;
import LLD.TicTacToe.strategy.RowWinningStrategy;
import LLD.TicTacToe.strategy.WinningStrategy;

public class Game extends GameSubject {
    private final Board board;
    private final Player player1;
    private final Player player2;
    private Player currentPlayer;
    private Player winner;
    private GameStatus status;
    private GameState state;
    private final List<WinningStrategy>winningStrategies;

    public Game(Player player1, Player player2){
        this.board = new Board(3);
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
        this.status = GameStatus.IN_PROGRESS;
        this.state = new InProgressState();
        this.winningStrategies = List.of(
            new RowWinningStrategy(),
            new ColumnWinningStrategy(),
            new DiagonalWinningStrategy()
        );
    }

    public void startGame(Scanner scanner){
        while(status == GameStatus.IN_PROGRESS){
            board.printBoard();
            if(board.isFull()){
                break;
            }
            System.out.printf("%n%s (%c) - Enter row, col: ", currentPlayer.getName(), currentPlayer.getSymbol().getChar());
            String input = scanner.nextLine().trim();
            String[] values = input.split(",");
            if(values.length != 2){
                System.out.println("Invalid input: please enter row, col");
                continue;
            }
            try {
                int row = Integer.parseInt(values[0].trim());
                int col = Integer.parseInt(values[1].trim());
                makeMove(currentPlayer, row, col);
            } catch (NumberFormatException e) {
                // TODO: handle exception
                System.out.println("Invalid input! Please enter numbers(e.g., 0, 1)");
            } catch(InvalidMoveException e){
                System.out.println("Invalid move: " + e.getMessage());
            }
        }
        // Game Over
        board.printBoard();

        System.out.println("========================================");
        System.out.println("Game status: " + status);
        if(winner != null){
            System.out.println("Winner: " + winner.getName() + " (" + winner.getSymbol().getChar() + ")");
        } else {
            System.out.println("It's a Draw!");
        }
        System.out.println("========================================\n");
    }

    public void makeMove(Player player, int row, int col){
        state.handleMove(this, player, row, col);
    }

    public boolean checkWinner(Player player){
        for(WinningStrategy strategy: winningStrategies){
            if(strategy.checkWinner(board, player)){
                return true;
            }
        }
        return false;
    }

    public void switchPlayer(){
        this.currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    public Board getBoard(){return board;}
    public Player getCurrentPlayer(){return currentPlayer;}
    public Player getWinner(){return winner;}
    public Player setWinner(Player winner){
        this.winner = winner;
        return winner;
    }
    public GameStatus getStatus(){return status;}
    public void setState(GameState state){this.state = state;}
    public void setStatus(GameStatus status){
        this.status = status;
        // Notify observers when the status changes to a finished state
        if(status != GameStatus.IN_PROGRESS){
            notifyObservers();
        }
    }
}
