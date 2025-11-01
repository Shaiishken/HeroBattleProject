package strategy;

import Hero.Hero;

public class MeleeAttack implements AttackStrategy {
    @Override public int damage(Hero attacker, Hero defender) { return 15; }
    @Override public String name() { return "Melee"; }
}