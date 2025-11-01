package strategy;

import Hero.Hero;

// +X flat damage
public class DamageBoostDecorator extends AttackDecorator {
    private final int flat;
    public DamageBoostDecorator(AttackStrategy inner, int flat) { super(inner); this.flat = flat; }
    @Override public int damage(Hero attacker, Hero defender) { return inner.damage(attacker, defender) + flat; }
    @Override public String name() { return inner.name() + "+Sharpened"; }
}