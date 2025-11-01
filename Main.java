

import Hero.Hero;
import command.*;
import factory.HeroFactory;
import observer.*;
import state.*;
import strategy.*;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Observers
        GameObserver consoleLogger = new ConsoleLogger();
        GameObserver announcer = new Announcer();

        // Factory Method — create heroes
        var factory = new HeroFactory();
        Hero warrior = factory.createWarrior("Aibek");
        Hero mage = factory.createMage("Dana");
        Hero archer = factory.createArcher("Ruslan");

        // Register observers (Observer pattern)
        warrior.registerObserver(consoleLogger);
        warrior.registerObserver(announcer);
        mage.registerObserver(consoleLogger);
        mage.registerObserver(announcer);
        archer.registerObserver(consoleLogger);
        archer.registerObserver(announcer);

        // Initial states (State pattern)
        warrior.setState(new NormalState());
        mage.setState(new DefensiveState()); // mage starts carefully
        archer.setState(new NormalState());

        // Command history (Command pattern)
        CommandHistory history = new CommandHistory();

        // Show strategy and apply a Decorator (Decorator pattern wraps strategy)
        // Warrior uses Melee + SharpenedEdges decorator for bonus damage
        warrior.changeStrategy(new DamageBoostDecorator(new MeleeAttack(), 5));
        // Mage uses Magic with Vampiric rune (lifesteal simulated via negative taken modifier)
        mage.changeStrategy(new LifeStealDecorator(new MagicAttack(), 0.2));
        // Archer uses Ranged with Precision decorator (+crit chance)
        archer.changeStrategy(new CriticalChanceDecorator(new RangedAttack(), 0.25, 1.5));

        Random rnd = new Random(42);

        // Simple round‑robin battle demonstration
        Hero[] order = {warrior, mage, archer};
        int round = 1;
        while (aliveCount(order) > 1) {
            System.out.println("\n========== ROUND " + round++ + " ==========");
            for (int i = 0; i < order.length; i++) {
                Hero attacker = order[i];
                if (!attacker.isAlive()) continue;
                Hero defender = pickTarget(order, i);
                if (defender == null) break;

                // Occasionally switch states/strategies via commands
                if (rnd.nextDouble() < 0.2) {
                    Command switchState = new SwitchStateCommand(attacker,
                            rnd.nextBoolean() ? new EnragedState() : new DefensiveState());
                    history.execute(switchState);
                }
                if (rnd.nextDouble() < 0.2) {
                    // swap to another base strategy randomly
                    AttackStrategy newStrat = switch (rnd.nextInt(3)) {
                        case 0 -> new MeleeAttack();
                        case 1 -> new RangedAttack();
                        default -> new MagicAttack();
                    };
                    Command switchStrat = new SwitchStrategyCommand(attacker, newStrat);
                    history.execute(switchStrat);
                }
                if (rnd.nextDouble() < 0.15) {
                    // Use potion (Command with undo support)
                    Command usePotion = new UsePotionCommand(attacker, 12);
                    history.execute(usePotion);
                }

                // Attack via Command so we can undo later
                Command attack = new AttackCommand(attacker, defender);
                history.execute(attack);

                if (aliveCount(order) <= 1) break;
            }
        }

        System.out.println("\n===== BATTLE OVER =====");
        for (Hero h : order) {
            System.out.println(h.getName() + " — HEALTH: " + h.getHealth() + (h.isAlive() ? " (alive)" : " (dead)"));
        }

        // Demonstrate undo of last 3 actions
        System.out.println("\nUndoing last 3 actions (Command.undo) ...");
        for (int i = 0; i < 3; i++) {
            history.undoLast();
        }

        System.out.println("\n===== FINAL STATE AFTER UNDO =====");
        for (Hero h : order) {
            System.out.println(h.getName() + " — HEALTH: " + h.getHealth() + (h.isAlive() ? " (alive)" : " (dead)"));
        }
    }

    private static int aliveCount(Hero[] arr) {
        int c = 0; for (Hero h : arr) if (h.isAlive()) c++; return c;
    }

    private static Hero pickTarget(Hero[] arr, int attackerIndex) {
        for (int offset = 1; offset < arr.length; offset++) {
            Hero candidate = arr[(attackerIndex + offset) % arr.length];
            if (candidate.isAlive()) return candidate;
        }
        return null;
    }
}
