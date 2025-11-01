package strategy;

import Hero.Hero;

public class RangedAttack implements AttackStrategy {
    @Override public int damage(Hero attacker, Hero defender) { return 12; }
    @Override public String name() { return "Ranged"; }
}