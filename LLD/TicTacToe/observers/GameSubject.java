package LLD.TicTacToe.observers;

import java.util.ArrayList;
import java.util.List;

import LLD.TicTacToe.Game;

public abstract class GameSubject {
    private final List<GameObserver> observers = new ArrayList<>();

    public void addObserver(GameObserver observer){
        observers.add(observer);
    }

    public void removeObserver(GameObserver observer){
        observers.remove(observer);
    }

    public void notifyObservers(){
        for(GameObserver observer: observers){
            // pass 'this' which is the Game instance
            observer.update((Game) this);
        }
    }
}
