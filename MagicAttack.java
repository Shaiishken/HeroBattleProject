package strategy;

import Hero.Hero;

public class MagicAttack implements AttackStrategy {
    @Override public int damage(Hero attacker, Hero defender) { return 18; }
    @Override public String name() { return "Magic"; }
}