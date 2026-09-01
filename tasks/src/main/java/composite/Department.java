package composite;

import java.util.ArrayList;
import java.util.List;

public class Department extends OrgComponent {
    private List<OrgComponent> children = new ArrayList<>();

    public Department(String name) {
        super(name);
    }

    @Override
    public void add(OrgComponent component) {
        children.add(component);
    }

    @Override
    public void remove(OrgComponent component) {
        children.remove(component);
    }

    @Override
    public OrgComponent getChild(int index) {
        return children.get(index);
    }

    @Override
    public double getTotalSalary() {
        double sum = 0;
        for (OrgComponent child : children) {
            sum += child.getTotalSalary();
        }
        return sum;
    }

    @Override
    public String toXml() {
        StringBuilder sb = new StringBuilder();
        sb.append("<Department>\n");
        for (OrgComponent child : children) {
            sb.append(child.toXml());
        }
        sb.append("</Department>\n");
        return sb.toString();
    }
}
