package com.coffeeshop.commands;

public interface Command {
    boolean execute();
    boolean undo();
}