package com.example.TaskTrackerService.cli;

public enum TaskType {
    ADD("add"),
    UPDATE("update"),
    DELETE("delete"),
    MARK_IN_PROGRESS("mark-in-progress"),
    MARK_DONE("mark-done"),
    LIST("list");

    private final String command;

    TaskType(String command) {
        this.command = command;
    }

    public String getCommand() {
        return command;
    }

    public static TaskType fromCommand(String command) {
        for (TaskType type : values()) {
            if (type.command.equalsIgnoreCase(command)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid task type: " + command);
    }
}
