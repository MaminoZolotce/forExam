package com.bank.command;
import java.util.Stack;

public class TransactionManager {
    private Stack<Command> history = new Stack<>();

    public void executeCommand(Command command) {
        command.execute();
        history.push(command);
    }

    public void undoLast() {
        if (!history.isEmpty()) {
            System.out.println(">>> Undoing last transaction...");
            Command command = history.pop();
            command.undo();
        }
    }
}
