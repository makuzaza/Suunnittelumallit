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

    public List<OrgComponent> getChildren() {
        return children;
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
        sb.append("<department name=\"").append(name).append("\">\n");
        for (OrgComponent child : children) {
            sb.append(child.toXml());
        }
        sb.append("</department>\n");
        return sb.toString();
    }
}
