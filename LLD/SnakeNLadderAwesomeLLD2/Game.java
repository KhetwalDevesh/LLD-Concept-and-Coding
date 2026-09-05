package SnakeNLadderAwesomeLLD2;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import SnakeNLadderAwesomeLLD2.enums.GameStatus;
import SnakeNLadderAwesomeLLD2.models.Board;
import SnakeNLadderAwesomeLLD2.models.BoardEntity;
import SnakeNLadderAwesomeLLD2.models.Dice;
import SnakeNLadderAwesomeLLD2.models.Player;

public class Game {
    private final Board board;
    private final Queue<Player>players;
    private final Dice dice;
    private Player winner;
    private GameStatus status;

    public Game(Builder builder){
        board = builder.board;
        players = new LinkedList<>(builder.players);
        dice = builder.dice;
        status = GameStatus.NOT_STARTED;
    }

    public void play(){
        this.status = GameStatus.IN_PROGRESS;
        while(status==GameStatus.IN_PROGRESS){
            Player currentPlayer = players.poll();
            takeTurn(currentPlayer);
            players.add(currentPlayer);
        }
        System.err.println(winner.getName() + " is the winner");
    }

    public void takeTurn(Player player){
        // roll dice
        int diceRolledValue = dice.roll();
        // move player position
        int toBePosition = player.getPosition() + diceRolledValue;
        if(toBePosition>board.getSize())return;
        int finalPosition = board.getFinalPosition(toBePosition);
        player.setPosition(finalPosition);
        if(finalPosition==board.getSize()){
            status = GameStatus.FINISHED;
            winner = player;
        }
        if(diceRolledValue==6){
            takeTurn(player);
        }
    }

    public static class Builder{
        private Board board;
        private Queue<Player>players;
        private Dice dice;

        public Builder setBoard(int boardSize, List<BoardEntity>boardEntities){
            this.board = new Board(boardSize, boardEntities);
            return this;
        }

        public Builder setPlayers(List<String>playerNames){
            this.players = new LinkedList<>();
            for(String playerName: playerNames){
                this.players.add(new Player(playerName));
            }
            return this;
        }

        public Builder setDice(Dice dice){
            this.dice = dice;
            return this;
        }

        public Game build(){
            return new Game(this);
        }
    }
}
