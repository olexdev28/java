class Processor {
    private String model;
    private double frequencyGHz;

    public Processor() {
        this.model = "Intel Core i5";
        this.frequencyGHz = 2.5;
    }

    public Processor(String model, double frequencyGHz) {
        this.model = model;
        this.frequencyGHz = frequencyGHz;
    }

    public String getInfo() {
        return model + " (" + frequencyGHz + " GHz)";
    }

    public String getInfo(boolean shortFormat) {
        if (shortFormat) {
            return model;
        }
        return getInfo();
    }
}

class ComputingDevice {
    protected String brand;
    protected int ramGb;
    protected Processor processor;

    public ComputingDevice() {
        this.brand = "Generic";
        this.ramGb = 8;
        this.processor = new Processor();
    }

    public ComputingDevice(String brand, int ramGb, Processor processor) {
        this.brand = brand;
        this.ramGb = ramGb;
        this.processor = processor;
    }

    public void displayInfo() {
        System.out.println("Пристрій: " + brand + ", ОЗП: " + ramGb + " ГБ, Процесор: " + processor.getInfo());
    }

    public void displayInfo(String prefix) {
        System.out.println(prefix + " -> Пристрій: " + brand + ", ОЗП: " + ramGb + " ГБ");
    }
}

class Laptop extends ComputingDevice {
    private double screenDiagonal;

    public Laptop() {
        super();
        this.screenDiagonal = 15.6;
    }

    public Laptop(String brand, int ramGb, Processor processor, double screenDiagonal) {
        super(brand, ramGb, processor);
        this.screenDiagonal = screenDiagonal;
    }

    @Override
    public void displayInfo() {
        System.out.println("Ноутбук: " + brand + ", Екран: " + screenDiagonal + "\", ОЗП: " + ramGb + " ГБ, Процесор: " + processor.getInfo());
    }

    public void checkBattery() {
        System.out.println("Рівень заряду батареї ноутбука " + brand + ": 85%");
    }
}

public class Main {
    public static void main(String[] args) {
        Processor proc1 = new Processor();
        Processor proc2 = new Processor("AMD Ryzen 7", 3.8);

        System.out.println(proc2.getInfo());
        System.out.println(proc2.getInfo(true));

        ComputingDevice device1 = new ComputingDevice();
        ComputingDevice device2 = new ComputingDevice("Dell", 16, proc1);

        device1.displayInfo();
        device2.displayInfo("Стаціонарний ПК");

        Laptop laptop1 = new Laptop();
        Laptop laptop2 = new Laptop("ASUS", 32, proc2, 16.0);

        laptop1.displayInfo();
        laptop2.displayInfo();
        laptop2.displayInfo("Робоча станція");
        laptop2.checkBattery();
    }
}