package observer;

import observer.GameEvent;

public interface Subject {
    void registerObserver(GameObserver o);
    void unregisterObserver(GameObserver o);
    void notifyObservers(GameEvent e);
}
