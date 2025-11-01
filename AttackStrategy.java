package strategy;

import Hero.Hero;

public interface AttackStrategy {
    int damage(Hero attacker, Hero defender);
    String name();
}