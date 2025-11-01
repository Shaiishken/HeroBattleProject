package command;

import Hero.Hero;
import strategy.AttackStrategy;

public class SwitchStrategyCommand implements Command {
    private final Hero hero; private final AttackStrategy next; private AttackStrategy prev;
    public SwitchStrategyCommand(Hero hero, AttackStrategy next) { this.hero = hero; this.next = next; }
    @Override public void execute() { prev = hero.getStrategy(); hero.changeStrategy(next); }
    @Override public void undo() { if (prev != null) hero.changeStrategy(prev); }
}
