package SnakeNLadderAwesomeLLD2;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

import SnakeNLadderAwesomeLLD2.models.Board;
import SnakeNLadderAwesomeLLD2.models.BoardEntity;
import SnakeNLadderAwesomeLLD2.models.Dice;
import SnakeNLadderAwesomeLLD2.models.Ladder;
import SnakeNLadderAwesomeLLD2.models.Player;
import SnakeNLadderAwesomeLLD2.models.Snake;

public class SnakeNLadderDemo {
    // Game
    //    - Builder()
    //         + setBoard(size, entities)
    //         + setDice()
    //         + setPlayers()
    //         + build()
    //    - Board
    //         - size
    //         - snakeAndLadders
    //    - BoardEntity
    //         - start
    //         - end
    //    - players
    //    - winner
    //    - dice
    //.   - status
    //    + startGame()
    //    + handleMove()

    // Player
    //   - name
    //   - position

    // Dice
    //   - minValue
    //   - maxValue
    //   + roll()
    public static void main(String[] args){
    List<BoardEntity>boardEntities = List.of(
        new Snake(89, 7),
        new Snake(77, 48),
        new Snake(63, 23),
        new Ladder(8, 88),
        new Ladder(18, 76)
    );
    List<String>players = Arrays.asList("Player1", "Player2", "Player3");
    Game game = new Game.Builder().setBoard(100, boardEntities).setDice(new Dice(1, 6)).setPlayers(players).build();
    game.play();
}
}
