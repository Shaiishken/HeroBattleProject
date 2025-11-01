package observer;

public class Announcer implements GameObserver {
    @Override public void onEvent(GameEvent e) {
        switch (e.type()) {
            case ATTACK -> System.out.println("📣 " + e.actor().getName() + " attacks! " + e.message());
            case DEATH -> System.out.println("💀 " + e.message());
            case HEALTH_CHANGED -> System.out.println("❤️ " + e.message());
            case STATE_CHANGED -> System.out.println("🌀 " + e.message());
            case STRATEGY_CHANGED -> System.out.println("🛠️ " + e.message());
        }
    }
}