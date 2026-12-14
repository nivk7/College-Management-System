package College_Project;

import java.util.Stack;

public class CommandHistoryManager {
    College college;
    private Stack<Command> commandHistory = new Stack<>();

    public CommandHistoryManager(College college) {
        this.college = college;
    }

    public void executeCommand(Department department, Component component) {
        Command command = new UpdateCommand(department, component);
        command.execute();
        this.commandHistory.push(command);
    }

    public void undoLastCommand() {
        if (!this.commandHistory.isEmpty()) {
            Command lastCommand = this.commandHistory.pop();
            lastCommand.undo();
            if (lastCommand instanceof UpdateCommand) {
                Component comp  = ((UpdateCommand) lastCommand).getComponent();
                if (comp instanceof Department)
                    college.removeDepartment((Department) comp);
            }
        } else {
            System.out.println("History is empty. Nothing to undo.");
        }
    }
}
