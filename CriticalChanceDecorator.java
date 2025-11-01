package strategy;

import Hero.Hero;

public class CriticalChanceDecorator extends AttackDecorator {
    private final double chance;
    private final double mult;
    public CriticalChanceDecorator(AttackStrategy inner, double chance, double mult) {
        super(inner); this.chance = chance; this.mult = mult;
    }
    @Override public int damage(Hero attacker, Hero defender) {
        int base = inner.damage(attacker, defender);
        if (Math.random() < chance) return (int)Math.round(base * mult);
        return base;
    }
    @Override public String name() { return inner.name() + "+Crit"; }
}