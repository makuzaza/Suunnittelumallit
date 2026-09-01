package composite;

public class Organization {
    private Department root;

    public Organization(String name) {
        root = new Department(name);
    }

    public Department getRoot() {
        return root;
    }

    public double getTotalSalary() {
        return root.getTotalSalary();
    }

    public String toXml() {
        return "<organization>" + root.toXml() + "</organization>";
    }
}
