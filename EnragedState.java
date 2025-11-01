package state;

import Hero.Hero;

public class EnragedState implements HeroState {
    @Override public String name() { return "Enraged"; }
    @Override public int modifyDamageDealt(Hero attacker, Hero defender, int base) { return (int)Math.round(base * 1.4); }
    @Override public int modifyDamageTaken(Hero self, int incoming) { return (int)Math.round(incoming * 1.2); }
}