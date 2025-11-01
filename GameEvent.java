package observer;

import Hero.Hero;

public record GameEvent(EventType type, Hero actor, Hero target, String message) { }