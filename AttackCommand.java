package command;

import Hero.Hero;

public class AttackCommand implements Command {
    private final Hero attacker; private final Hero defender;
    private int dealt;
    public AttackCommand(Hero attacker, Hero defender) { this.attacker = attacker; this.defender = defender; }
    @Override public void execute() {
        int hpBefore = defender.getHealth();
        attacker.attack(defender);
        dealt = Math.max(0, hpBefore - defender.getHealth());
    }
    @Override public void undo() { if (dealt > 0) defender.heal(dealt); }
}