package composite;

public class Main {
    public static void main(String[] args) {
        Organization org = new Organization("MyCompany");

        Department dev = new Department("Development");
        Department hr = new Department("HR");

        Employee alice = new Employee("Alice", 3000);
        Employee bob = new Employee("Bob", 4000);
        Employee charlie = new Employee("Charlie", 5000);

        dev.add(alice);
        dev.add(bob);
        hr.add(charlie);

        org.getRoot().add(dev);
        org.getRoot().add(hr);

        System.out.println("Total salary: " + org.getTotalSalary());
        System.out.println(org.toXml());

        dev.remove(bob);
        System.out.println("Total salary after removing Bob: " + org.getTotalSalary());
        System.out.println(org.toXml());
    }
}
