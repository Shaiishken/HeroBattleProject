package state;

import Hero.Hero;

public class DefensiveState implements HeroState {
    @Override public String name() { return "Defensive"; }
    @Override public int modifyDamageTaken(Hero self, int incoming) { return Math.max(0, (int)Math.round(incoming * 0.7)); }
}