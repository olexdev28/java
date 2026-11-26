interface Portable {
    void chargeBattery();
    int getBatteryLevel();
}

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

abstract class ComputingDevice {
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

    public abstract void performTask(String taskName);

    public void displayInfo() {
        System.out.println("Пристрій: " + brand + ", ОЗП: " + ramGb + " ГБ, Процесор: " + processor.getInfo());
    }

    public void displayInfo(String prefix) {
        System.out.println(prefix + " -> Пристрій: " + brand + ", ОЗП: " + ramGb + " ГБ");
    }
}

class DesktopPC extends ComputingDevice {
    private String caseType;

    public DesktopPC() {
        super();
        this.caseType = "Mid-Tower";
    }

    public DesktopPC(String brand, int ramGb, Processor processor, String caseType) {
        super(brand, ramGb, processor);
        this.caseType = caseType;
    }

    @Override
    public void performTask(String taskName) {
        System.out.println("Стаціонарний ПК " + brand + " виконує важке завдання: " + taskName);
    }

    @Override
    public void displayInfo() {
        System.out.println("ПК: " + brand + ", Корпус: " + caseType + ", ОЗП: " + ramGb + " ГБ, Процесор: " + processor.getInfo());
    }
}

class Laptop extends ComputingDevice implements Portable {
    private double screenDiagonal;
    private int batteryLevel;

    public Laptop() {
        super();
        this.screenDiagonal = 15.6;
        this.batteryLevel = 85;
    }

    public Laptop(String brand, int ramGb, Processor processor, double screenDiagonal, int batteryLevel) {
        super(brand, ramGb, processor);
        this.screenDiagonal = screenDiagonal;
        this.batteryLevel = batteryLevel;
    }

    @Override
    public void performTask(String taskName) {
        System.out.println("Ноутбук " + brand + " виконує завдання в автономному режимі: " + taskName);
    }

    @Override
    public void chargeBattery() {
        this.batteryLevel = 100;
        System.out.println("Батарея ноутбука " + brand + " повністю заряджена.");
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public void displayInfo() {
        System.out.println("Ноутбук: " + brand + ", Екран: " + screenDiagonal + "\", Заряд: " + batteryLevel + "%, ОЗП: " + ramGb + " ГБ, Процесор: " + processor.getInfo());
    }
}

public class Main {
    public static void main(String[] args) {
        Processor proc1 = new Processor();
        Processor proc2 = new Processor("AMD Ryzen 7", 3.8);

        DesktopPC pc = new DesktopPC("Dell", 16, proc1, "Full-Tower");
        pc.displayInfo();
        pc.performTask("Рендеринг відео");

        Laptop laptop = new Laptop("ASUS", 32, proc2, 16.0, 45);
        laptop.displayInfo();
        laptop.performTask("Компіляція проєкту");
        System.out.println("Поточний заряд: " + laptop.getBatteryLevel() + "%");
        laptop.chargeBattery();
        laptop.displayInfo();
    }
}