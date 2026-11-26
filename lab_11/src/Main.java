import java.sql.*;
import java.util.Scanner;

public class Main {
    private static final String URL = "jdbc:sqlite:laptops.db";

    public static void main(String[] args) {
        createDatabaseAndTable();
        insertInitialDataIfEmpty();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Переглянути БД");
            System.out.println("2. Додати новий запис");
            System.out.println("3. Вибірка записів (ОЗП >= заданого значення)");
            System.out.println("4. Редагувати запис");
            System.out.println("5. Видалити запис");
            System.out.println("0. Вихід");
            System.out.print("Оберіть дію: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    viewAll();
                    break;
                case 2:
                    System.out.print("Бренд: ");
                    String brand = scanner.nextLine();
                    System.out.print("ОЗП (ГБ): ");
                    int ram = scanner.nextInt();
                    System.out.print("Діагональ екрана: ");
                    double diagonal = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Модель процесора: ");
                    String procModel = scanner.nextLine();
                    System.out.print("Частота процесора (ГГц): ");
                    double procFreq = scanner.nextDouble();
                    addLaptop(brand, ram, diagonal, procModel, procFreq);
                    break;
                case 3:
                    System.out.print("Мінімальний обсяг ОЗП (ГБ): ");
                    int minRam = scanner.nextInt();
                    filterByRam(minRam);
                    break;
                case 4:
                    System.out.print("ID запису для редагування: ");
                    int editId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Новий бренд: ");
                    String newBrand = scanner.nextLine();
                    System.out.print("Новий обсяг ОЗП (ГБ): ");
                    int newRam = scanner.nextInt();
                    System.out.print("Нова діагональ екрана: ");
                    double newDiagonal = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Нова модель процесора: ");
                    String newProcModel = scanner.nextLine();
                    System.out.print("Нова частота процесора (ГГц): ");
                    double newProcFreq = scanner.nextDouble();
                    updateLaptop(editId, newBrand, newRam, newDiagonal, newProcModel, newProcFreq);
                    break;
                case 5:
                    System.out.print("ID запису для видалення: ");
                    int deleteId = scanner.nextInt();
                    deleteLaptop(deleteId);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Невірний вибір.");
            }
        }
    }

    private static void createDatabaseAndTable() {
        String sql = "CREATE TABLE IF NOT EXISTS laptops (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "brand TEXT NOT NULL, " +
                "ram_gb INTEGER NOT NULL CHECK(ram_gb > 0), " +
                "screen_diagonal REAL NOT NULL CHECK(screen_diagonal > 0), " +
                "processor_model TEXT NOT NULL, " +
                "processor_freq REAL NOT NULL CHECK(processor_freq > 0)" +
                ");";

        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Помилка створення БД: " + e.getMessage());
        }
    }

    private static void insertInitialDataIfEmpty() {
        String countSql = "SELECT COUNT(*) FROM laptops";
        boolean isEmpty = false;

        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(countSql)) {
            if (rs.next() && rs.getInt(1) == 0) {
                isEmpty = true;
            }
        } catch (SQLException e) {
            System.out.println("Помилка ініціалізації даних: " + e.getMessage());
        }

        if (isEmpty) {
            addLaptop("ASUS", 16, 15.6, "Intel Core i5", 2.5);
            addLaptop("Lenovo", 8, 14.0, "AMD Ryzen 5", 2.1);
            addLaptop("Apple", 16, 13.3, "Apple M2", 3.5);
            addLaptop("Dell", 32, 17.3, "Intel Core i7", 3.8);
            addLaptop("MSI", 64, 17.0, "Intel Core i9", 4.2);
        }
    }

    private static void viewAll() {
        String sql = "SELECT * FROM laptops";
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.printf("ID: %d | Бренд: %s | ОЗП: %d ГБ | Екран: %.1f\" | Процесор: %s (%.1f GHz)%n",
                        rs.getInt("id"),
                        rs.getString("brand"),
                        rs.getInt("ram_gb"),
                        rs.getDouble("screen_diagonal"),
                        rs.getString("processor_model"),
                        rs.getDouble("processor_freq"));
            }
        } catch (SQLException e) {
            System.out.println("Помилка читання БД: " + e.getMessage());
        }
    }

    private static void addLaptop(String brand, int ramGb, double diagonal, String procModel, double procFreq) {
        String sql = "INSERT INTO laptops(brand, ram_gb, screen_diagonal, processor_model, processor_freq) VALUES(?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, brand);
            pstmt.setInt(2, ramGb);
            pstmt.setDouble(3, diagonal);
            pstmt.setString(4, procModel);
            pstmt.setDouble(5, procFreq);
            pstmt.executeUpdate();
            System.out.println("Запис успішно додано.");
        } catch (SQLException e) {
            System.out.println("Помилка додавання запису: " + e.getMessage());
        }
    }

    private static void filterByRam(int minRam) {
        String sql = "SELECT * FROM laptops WHERE ram_gb >= ?";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, minRam);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    System.out.printf("ID: %d | Бренд: %s | ОЗП: %d ГБ | Екран: %.1f\" | Процесор: %s (%.1f GHz)%n",
                            rs.getInt("id"),
                            rs.getString("brand"),
                            rs.getInt("ram_gb"),
                            rs.getDouble("screen_diagonal"),
                            rs.getString("processor_model"),
                            rs.getDouble("processor_freq"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Помилка вибірки: " + e.getMessage());
        }
    }

    private static void updateLaptop(int id, String brand, int ramGb, double diagonal, String procModel, double procFreq) {
        String sql = "UPDATE laptops SET brand = ?, ram_gb = ?, screen_diagonal = ?, processor_model = ?, processor_freq = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, brand);
            pstmt.setInt(2, ramGb);
            pstmt.setDouble(3, diagonal);
            pstmt.setString(4, procModel);
            pstmt.setDouble(5, procFreq);
            pstmt.setInt(6, id);
            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                System.out.println("Запис успішно оновлено.");
            } else {
                System.out.println("Запис з таким ID не знайдено.");
            }
        } catch (SQLException e) {
            System.out.println("Помилка редагування запису: " + e.getMessage());
        }
    }

    private static void deleteLaptop(int id) {
        String sql = "DELETE FROM laptops WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                System.out.println("Запис успішно видалено.");
            } else {
                System.out.println("Запис з таким ID не знайдено.");
            }
        } catch (SQLException e) {
            System.out.println("Помилка видалення запису: " + e.getMessage());
        }
    }
}