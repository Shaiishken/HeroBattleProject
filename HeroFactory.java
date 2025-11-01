package factory;

import Hero.Hero;

public class HeroFactory {
    public Hero createWarrior(String name) { return new Warrior(name); }
    public Hero createMage(String name) { return new Mage(name); }
    public Hero createArcher(String name) { return new Archer(name); }
}