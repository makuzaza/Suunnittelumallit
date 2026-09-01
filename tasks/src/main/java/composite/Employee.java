package composite;

public class Employee extends OrgComponent {
    private double salary;

    public Employee(String name, double salary) {
        super(name);
        this.salary = salary;
    }

    @Override
    public double getTotalSalary() {
        return salary;
    }

    @Override
    public String toXml() {
        return "<employee name=\"" + name + "\" salary=\"" + salary + "\"/>\n";
    }

    @Override
    public void add(OrgComponent component) {
        // Employees cannot have children
    }

    @Override
    public void remove(OrgComponent component) {
        // Employees cannot have children
    }

    @Override
    public OrgComponent getChild(int index) {
        // Employees cannot have children
        return null;
    }
}
