package ChessGame.models;

import java.util.Scanner;

import ChessGame.enums.Color;
import ChessGame.exception.InvalidMoveException;
import ChessGame.pieces.Piece;

public class Game {
    private final Board board;
    private Player whitePlayer, blackPlayer;
    private Player currentPlayer;

    public Game(){
        board = new Board();
    }

    public void setPlayers(String whitePlayerName, String blackPlayerName){
        this.whitePlayer = new Player(whitePlayerName, Color.WHITE);
        this.blackPlayer = new Player(blackPlayerName, Color.BLACK);
        this.currentPlayer = whitePlayer;
    }

    public void start(){
        // Game loop
        while(!isGameOver()){
            Player player = currentPlayer;
            System.out.println(player.getName() + "'s turn.");
            // Get move from the player
            Move move = getPlayerMove(player);
            // Make the move on the board
            try {
                board.movePiece(move);
            } catch (InvalidMoveException e) {
                // TODO: handle exception
                System.out.println(e.getMessage());
                System.out.println("Try again!");
                continue;
            }
            // Switch to next player
            switchTurn();
        }
        // Display game result
        displayResult();
    }

    private void switchTurn(){
        currentPlayer = currentPlayer == whitePlayer ? blackPlayer : whitePlayer;
    }

    private boolean isGameOver(){
        return board.isCheckmate(whitePlayer.getColor()) || board.isCheckmate(blackPlayer.getColor()) || board.isStalemate(whitePlayer.getColor()) || board.isStalemate(blackPlayer.getColor());
    }

    private Move getPlayerMove(Player player){
        // For simplicity, let's assume the player enters the move via console input
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter source row: ");
        int sourceRow = scanner.nextInt();
        System.out.println("Enter source column: ");
        int sourceCol = scanner.nextInt();
        System.out.println("Enter destination row: ");
        int destRow = scanner.nextInt();
        System.out.println("Enter destination column: ");
        int destCol = scanner.nextInt();

        Piece piece = board.getPiece(sourceRow, sourceCol);
        if(piece == null || piece.getColor() != player.getColor()){
            throw new IllegalArgumentException("Invalid piece selection!");
        }
        return new Move(board.getCell(sourceRow, sourceCol), board.getCell(destRow, destCol));
    }

    private void displayResult(){
        if(board.isCheckmate(Color.WHITE)){
            System.out.println("Black wins by Checkmate!");
        } else if(board.isCheckmate(Color.BLACK)){
            System.out.println("White wins by checkmate!");
        } else if(board.isStalemate(Color.WHITE) || board.isStalemate(Color.BLACK)){
            System.out.println("The game ends in a stalemate!");
        }
    }
}
