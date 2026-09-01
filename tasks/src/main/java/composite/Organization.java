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
        StringBuilder sb = new StringBuilder();
        sb.append("<organization name=\"").append(root.getName()).append("\">\n");
        for (OrgComponent child : root.getChildren()) {
            sb.append(child.toXml());
        }
        sb.append("</organization>");
        return sb.toString();
    }
}
