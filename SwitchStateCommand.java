package command;

import Hero.Hero;
import state.HeroState;

public class SwitchStateCommand implements Command {
    private final Hero hero; private final HeroState next; private HeroState prev;
    public SwitchStateCommand(Hero hero, HeroState next) { this.hero = hero; this.next = next; }
    @Override public void execute() { prev = hero.getState(); hero.setState(next); }
    @Override public void undo() { if (prev != null) hero.setState(prev); }
}

