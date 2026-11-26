import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

class Processor {
    private String model;
    private double frequencyGHz;

    public Processor(String model, double frequencyGHz) {
        this.model = model;
        this.frequencyGHz = frequencyGHz;
    }

    public String getInfo() {
        return model + " (" + frequencyGHz + " GHz)";
    }
}

class Laptop {
    private String brand;
    private int ramGb;
    private double screenDiagonal;
    private Processor processor;

    public Laptop(String brand, int ramGb, double screenDiagonal, Processor processor) {
        this.brand = brand;
        this.ramGb = ramGb;
        this.screenDiagonal = screenDiagonal;
        this.processor = processor;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getRamGb() {
        return ramGb;
    }

    public void setRamGb(int ramGb) {
        this.ramGb = ramGb;
    }

    public double getScreenDiagonal() {
        return screenDiagonal;
    }

    public void setScreenDiagonal(double screenDiagonal) {
        this.screenDiagonal = screenDiagonal;
    }

    public void displayInfo() {
        System.out.println("Ноутбук: " + brand + ", ОЗП: " + ramGb + " ГБ, Екран: " + screenDiagonal + "\", Процесор: " + processor.getInfo());
    }
}

class LaptopStorage {
    private Laptop[] laptops;

    public LaptopStorage() {
        this.laptops = new Laptop[]{
                new Laptop("ASUS", 16, 15.6, new Processor("Intel Core i5", 2.5)),
                new Laptop("Lenovo", 8, 14.0, new Processor("AMD Ryzen 5", 2.1)),
                new Laptop("Apple", 16, 13.3, new Processor("Apple M2", 3.5)),
                new Laptop("Dell", 32, 17.3, new Processor("Intel Core i7", 3.8)),
                new Laptop("HP", 8, 15.6, new Processor("Intel Core i3", 2.0)),
                new Laptop("Acer", 16, 16.0, new Processor("AMD Ryzen 7", 3.2)),
                new Laptop("MSI", 64, 17.0, new Processor("Intel Core i9", 4.2)),
                new Laptop("Samsung", 16, 13.3, new Processor("Intel Core i5", 2.6)),
                new Laptop("Huawei", 8, 14.2, new Processor("AMD Ryzen 5", 2.3)),
                new Laptop("Gigabyte", 32, 15.6, new Processor("Intel Core i7", 3.6))
        };
    }

    public void printAll() {
        for (int i = 0; i < laptops.length; i++) {
            System.out.print("[" + i + "] ");
            laptops[i].displayInfo();
        }
    }

    public void modifyElement(int index, String newBrand, int newRam, double newDiagonal) {
        if (index >= 0 && index < laptops.length) {
            laptops[index].setBrand(newBrand);
            laptops[index].setRamGb(newRam);
            laptops[index].setScreenDiagonal(newDiagonal);
        } else {
            System.out.println("Некоректний індекс елемента.");
        }
    }

    public void filterByRam(int minRam) {
        for (Laptop laptop : laptops) {
            if (laptop.getRamGb() > minRam) {
                laptop.displayInfo();
            }
        }
    }

    public void sortByRamAscending() {
        Arrays.sort(laptops, Comparator.comparingInt(Laptop::getRamGb));
    }

    public void sortByRamDescending() {
        Arrays.sort(laptops, Comparator.comparingInt(Laptop::getRamGb).reversed());
    }

    public void sortByBrandAscending() {
        Arrays.sort(laptops, Comparator.comparing(Laptop::getBrand, String.CASE_INSENSITIVE_ORDER));
    }

    public void sortByBrandDescending() {
        Arrays.sort(laptops, Comparator.comparing(Laptop::getBrand, String.CASE_INSENSITIVE_ORDER).reversed());
    }

    public void filterByBrandRegex(String regex) {
        for (Laptop laptop : laptops) {
            if (laptop.getBrand().matches(regex)) {
                laptop.displayInfo();
            }
        }
    }

    public void printMinMaxRamInfo() {
        if (laptops.length == 0) {
            return;
        }
        Laptop minLaptop = laptops[0];
        Laptop maxLaptop = laptops[0];

        for (Laptop laptop : laptops) {
            if (laptop.getRamGb() < minLaptop.getRamGb()) {
                minLaptop = laptop;
            }
            if (laptop.getRamGb() > maxLaptop.getRamGb()) {
                maxLaptop = laptop;
            }
        }

        System.out.println("Найменший обсяг ОЗП " + minLaptop.getRamGb() + " ГБ має ноутбук " + minLaptop.getBrand() +
                ", найбільший - " + maxLaptop.getRamGb() + " ГБ - " + maxLaptop.getBrand() + ".");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LaptopStorage storage = new LaptopStorage();

        System.out.println("=== Початковий масив ===");
        storage.printAll();

        System.out.println("\n=== Сортування за зростанням бренду ===");
        storage.sortByBrandAscending();
        storage.printAll();

        System.out.println("\n=== Сортування за спаданням бренду ===");
        storage.sortByBrandDescending();
        storage.printAll();

        System.out.println("\n=== Ноутбуки, бренд яких починається на літеру 'A' ===");
        storage.filterByBrandRegex("(?i)^A.*");

        System.out.println("\n=== Інформація про мінімальне та максимальне значення ОЗП ===");
        storage.printMinMaxRamInfo();
    }
}