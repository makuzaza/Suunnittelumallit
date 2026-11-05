package builder;

public class GamingComputerBuilder implements ComputerBuilder {
    private final Computer computer = new Computer();

    @Override
    public void buildProcessor() {
        computer.setProcessor("Intel i9");
    }

    @Override
    public void buildRAM() {
        computer.setRamGB(32);
    }

    @Override
    public void buildHardDrive() {
        computer.setHardDrive("2 TB SSD");
    }

    @Override
    public void buildGraphicsCard() {
        computer.setGraphicsCard("RTX 4090");
    }

    @Override
    public void buildOperatingSystem() {
        computer.setOperatingSystem("Windows 11");
    }

    @Override
    public Computer getComputer() {
        return computer;
    }
}
