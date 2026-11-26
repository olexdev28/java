import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Processor implements Serializable {
    private static final long serialVersionUID = 1L;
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

class Laptop implements Serializable {
    private static final long serialVersionUID = 1L;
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
        this.laptops = new Laptop[0];
    }

    public void loadFromTextFile(String filename) {
        List<Laptop> list = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(";");
                if (parts.length == 5) {
                    String brand = parts[0].trim();
                    int ram = Integer.parseInt(parts[1].trim());
                    double diagonal = Double.parseDouble(parts[2].trim().replace(',', '.'));
                    String procModel = parts[3].trim();
                    double procFreq = Double.parseDouble(parts[4].trim().replace(',', '.'));

                    list.add(new Laptop(brand, ram, diagonal, new Processor(procModel, procFreq)));
                }
            }
            this.laptops = list.toArray(new Laptop[0]);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Помилка зчитування з текстового файлу: " + e.getMessage());
        }
    }

    public void saveToBinaryFile(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(laptops);
        } catch (IOException e) {
            System.out.println("Помилка запису у бінарний файл: " + e.getMessage());
        }
    }

    public void loadFromBinaryFile(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            this.laptops = (Laptop[]) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Помилка зчитування з бінарного файлу: " + e.getMessage());
        }
    }

    public void printAll() {
        for (int i = 0; i < laptops.length; i++) {
            System.out.print("[" + i + "] ");
            laptops[i].displayInfo();
        }
    }

    public void sortByBrandAscending() {
        Arrays.sort(laptops, Comparator.comparing(Laptop::getBrand, String.CASE_INSENSITIVE_ORDER));
    }

    public void sortByRamDescending() {
        Arrays.sort(laptops, Comparator.comparingInt(Laptop::getRamGb).reversed());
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
    private static void createSampleTextFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
                writer.println("ASUS;16;15.6;Intel Core i5;2.5");
                writer.println("Lenovo;8;14.0;AMD Ryzen 5;2.1");
                writer.println("Apple;16;13.3;Apple M2;3.5");
                writer.println("Dell;32;17.3;Intel Core i7;3.8");
                writer.println("HP;8;15.6;Intel Core i3;2.0");
                writer.println("Acer;16;16.0;AMD Ryzen 7;3.2");
                writer.println("MSI;64;17.0;Intel Core i9;4.2");
                writer.println("Samsung;16;13.3;Intel Core i5;2.6");
                writer.println("Huawei;8;14.2;AMD Ryzen 5;2.3");
                writer.println("Gigabyte;32;15.6;Intel Core i7;3.6");
            } catch (IOException e) {
                System.out.println("Не вдалося створити тестовий текстовий файл.");
            }
        }
    }

    public static void main(String[] args) {
        String textFile = "laptops.txt";
        String binaryFile = "sorted_laptops.dat";

        createSampleTextFile(textFile);

        LaptopStorage storage = new LaptopStorage();
        storage.loadFromTextFile(textFile);

        System.out.println("=== Зчитано з текстового файлу ===");
        storage.printAll();

        storage.sortByBrandAscending();
        storage.saveToBinaryFile(binaryFile);

        LaptopStorage loadedStorage = new LaptopStorage();
        loadedStorage.loadFromBinaryFile(binaryFile);

        System.out.println("\n=== Зчитано з нетекстового (бінарного) файлу після сортування ===");
        loadedStorage.printAll();

        System.out.println("\n=== Ноутбуки, бренд яких починається на 'A' ===");
        loadedStorage.filterByBrandRegex("(?i)^A.*");

        System.out.println("\n=== Мін/Макс ОЗП ===");
        loadedStorage.printMinMaxRamInfo();
    }
}