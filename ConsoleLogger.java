package observer;

public class ConsoleLogger implements GameObserver {
    @Override public void onEvent(GameEvent e) { System.out.println("[LOG] " + e.message()); }
}