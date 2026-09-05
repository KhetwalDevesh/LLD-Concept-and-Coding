package DesignPatterns.Behavioral.state2;

public class MediaPlayerState {

    interface PlayerState {
        void play(MediaPlayer player);

        void pause(MediaPlayer player);

        void stop(MediaPlayer player);
    }

    public static class PlayingState implements PlayerState {
        public void play(MediaPlayer player) {
            System.out.println("Already in playing state");
        }

        public void pause(MediaPlayer player) {
            player.setState(new PausedState());
            System.out.println("Player paused");
        }

        public void stop(MediaPlayer player) {
            player.setState(new StoppedState());
            System.out.println("Player stopped");
        }
    }

    public static class PausedState implements PlayerState {
        public void play(MediaPlayer player) {
            System.out.println("Already in playing state");
        }

        public void pause(MediaPlayer player) {
            player.setState(new PausedState());
            System.out.println("Player paused");
        }

        public void stop(MediaPlayer player) {
            player.setState(new StoppedState());
            System.out.println("Player stopped");
        }
    }

    public static class StoppedState implements PlayerState {
        public void play(MediaPlayer player) {
            player.setState(new PlayingState());
            System.out.println("Player started.");
        }

        public void pause(MediaPlayer player) {
            System.out.println("Player already stopped");
        }

        public void stop(MediaPlayer player) {
            System.out.println("Already in stopped mode.");
        }
    }

    static class MediaPlayer {
        PlayerState currentState;

        public MediaPlayer(PlayerState state) {
            this.currentState = state;
        }

        void setState(PlayerState state) {
            this.currentState = state;
        }

        void play() {
            currentState.play(this);
        }

        void pause() {
            currentState.pause(this);
        }

        void stop() {
            currentState.stop(this);
        }
    }

    public static void main(String[] args) {
        MediaPlayer player = new MediaPlayer(new StoppedState());
        player.play();
        player.stop();
        player.pause();
        player.play();
        player.play();
    }

}
