package command;

import Hero.Hero;

public class UsePotionCommand implements Command {
    private final Hero target; private final int amount;
    public UsePotionCommand(Hero target, int amount) { this.target = target; this.amount = amount; }
    @Override public void execute() { target.heal(amount); }
    @Override public void undo() { target.takeDamage(amount); }
}