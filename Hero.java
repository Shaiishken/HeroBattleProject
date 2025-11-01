package Hero;

import observer.*;
import state.*;
import strategy.AttackStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Hero implements Subject {
    private final String name;
    private int health;
    private AttackStrategy strategy;
    private HeroState state = new NormalState();
    private final List<GameObserver> observers = new ArrayList<>();

    protected Hero(String name, int health) {
        this.name = Objects.requireNonNull(name);
        this.health = health;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public boolean isAlive() { return health > 0; }
    public AttackStrategy getStrategy() { return strategy; }
    public HeroState getState() { return state; }

    public void changeStrategy(AttackStrategy newStrategy) {
        this.strategy = newStrategy;
        notifyObservers(new GameEvent(EventType.STRATEGY_CHANGED, this, null,
                name + " switched strategy to " + newStrategy.name()));
    }

    public void setState(HeroState newState) {
        this.state.onExit(this);
        this.state = newState;
        this.state.onEnter(this);
        notifyObservers(new GameEvent(EventType.STATE_CHANGED, this, null,
                name + " entered state: " + newState.name()));
    }

    public void attack(Hero target) {
        if (!isAlive()) return;
        int baseDamage = strategy.damage(this, target);
        int dealt = state.modifyDamageDealt(this, target, baseDamage);
        target.takeDamage(dealt);
        notifyObservers(new GameEvent(EventType.ATTACK, this, target,
                name + " hits " + target.name + " for " + dealt + " using " + strategy.name()));
        if (!target.isAlive()) {
            notifyObservers(new GameEvent(EventType.DEATH, target, this,
                    target.name + " has fallen!"));
        }
    }

    public void takeDamage(int raw) {
        int adjusted = state.modifyDamageTaken(this, raw);
        health = Math.max(0, health - adjusted);
        notifyObservers(new GameEvent(EventType.HEALTH_CHANGED, this, null,
                name + " took " + adjusted + " damage -> HP=" + health));
    }

    public void heal(int amount) {
        if (amount <= 0) return;
        health += amount;
        notifyObservers(new GameEvent(EventType.HEALTH_CHANGED, this, null,
                name + " healed for " + amount + " -> HP=" + health));
    }

    // Observer plumbing
    @Override public void registerObserver(GameObserver o) { observers.add(o); }
    @Override public void unregisterObserver(GameObserver o) { observers.remove(o); }
    @Override public void notifyObservers(GameEvent e) { for (var o : observers) o.onEvent(e); }
}