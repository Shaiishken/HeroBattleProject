package strategy;


public abstract class AttackDecorator implements AttackStrategy {
    protected final AttackStrategy inner;
    protected AttackDecorator(AttackStrategy inner) { this.inner = inner; }
    @Override public String name() { return inner.name(); }
}


