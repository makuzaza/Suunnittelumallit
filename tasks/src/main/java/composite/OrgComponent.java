package composite;

public abstract class OrgComponent {
    protected String name;

    public OrgComponent(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String toXml();
    public abstract double getTotalSalary();
    public abstract void add(OrgComponent component);
    public abstract void remove(OrgComponent component);
    public abstract OrgComponent getChild(int index);
}
