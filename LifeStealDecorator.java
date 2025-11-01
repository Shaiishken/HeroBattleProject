package strategy;

import Hero.Hero;

public class LifeStealDecorator extends AttackDecorator {
    private final double steal;
    public LifeStealDecorator(AttackStrategy inner, double steal) { super(inner); this.steal = steal; }
    @Override public int damage(Hero attacker, Hero defender) {
        int dmg = inner.damage(attacker, defender);
        int heal = (int)Math.max(1, Math.round(dmg * steal));
        attacker.heal(heal);
        return dmg;
    }
    @Override public String name() { return inner.name() + "+Leech"; }
}
