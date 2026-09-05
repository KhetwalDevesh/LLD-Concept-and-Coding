package ChessGame;

import ChessGame.models.Game;

public class ChessGameDemo {
    public static void run(){
        Game game = new Game();
        game.setPlayers("Alice", "Bob");
        game.start();
    }
}
