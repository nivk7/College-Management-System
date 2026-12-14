package College_Project;

public class UpdateCommand implements Command{
    private Department department;
    private Component component;

    public UpdateCommand(Department department, Component component) {
        this.department = department;
        this.component = component;
    }

    public Component getComponent() {
        return component;
    }

    @Override
    public void execute() {
        department.addComponent(component);
    }

    @Override
    public void undo() {
        department.removeComponent(component);
    }
}
