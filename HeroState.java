package state;

import Hero.Hero;

public interface HeroState {
    String name();
    default void onEnter(Hero h) {}
    default void onExit(Hero h) {}
    default int modifyDamageDealt(Hero attacker, Hero defender, int base) { return base; }
    default int modifyDamageTaken(Hero self, int incoming) { return incoming; }
}