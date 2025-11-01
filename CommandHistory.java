package command;

import command.Command;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandHistory {
    private final Deque<Command> stack = new ArrayDeque<>();
    public void execute(Command c) { c.execute(); stack.push(c); }
    public void undoLast() { if (!stack.isEmpty()) stack.pop().undo(); }
}