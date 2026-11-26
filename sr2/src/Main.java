import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Клас, що представляє процесор обчислювального пристрою.
 */
class Processor implements Serializable {
    private static final long serialVersionUID = 1L;
    private String model;
    private double frequencyGHz;

    /**
     * Конструктор процесора.
     *
     * @param model        назва моделі процесора
     * @param frequencyGHz тактова частота у ГГц
     */
    public Processor(String model, double frequencyGHz) {
        this.model = model;
        this.frequencyGHz = frequencyGHz;
    }

    /**
     * Повертає модель процесора.
     *
     * @return модель процесора
     */
    public String getModel() {
        return model;
    }

    /**
     * Встановлює модель процесора.
     *
     * @param model нова модель процесора
     */
    public void setModel(String model) {
        this.model = model;
    }

    /**
     * Повертає частоту процесора.
     *
     * @return частота у ГГц
     */
    public double getFrequencyGHz() {
        return frequencyGHz;
    }

    /**
     * Встановлює частоту процесора.
     *
     * @param frequencyGHz нова частота у ГГц
     */
    public void setFrequencyGHz(double frequencyGHz) {
        this.frequencyGHz = frequencyGHz;
    }

    /**
     * Повертає текстову інформацію про процесор.
     *
     * @return рядок із моделлю та частотою
     */
    public String getInfo() {
        return model + " (" + frequencyGHz + " GHz)";
    }
}

/**
 * Клас, що представляє ноутбук як обчислювальний пристрій.
 */
class Laptop implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String brand;
    private int ramGb;
    private double screenDiagonal;
    private Processor processor;

    /**
     * Конструктор ноутбука без ідентифікатора БД.
     *
     * @param brand          бренд ноутбука
     * @param ramGb          обсяг оперативної пам'яті у ГБ
     * @param screenDiagonal діагональ екрана у дюймах
     * @param processor      об'єкт процесора
     */
    public Laptop(String brand, int ramGb, double screenDiagonal, Processor processor) {
        this(0, brand, ramGb, screenDiagonal, processor);
    }

    /**
     * Повний конструктор ноутбука з ідентифікатором БД.
     *
     * @param id             унікальний ідентифікатор запису
     * @param brand          бренд ноутбука
     * @param ramGb          обсяг оперативної пам'яті у ГБ
     * @param screenDiagonal діагональ екрана у дюймах
     * @param processor      об'єкт процесора
     */
    public Laptop(int id, String brand, int ramGb, double screenDiagonal, Processor processor) {
        this.id = id;
        this.brand = brand;
        this.ramGb = ramGb;
        this.screenDiagonal = screenDiagonal;
        this.processor = processor;
    }

    /**
     * Повертає ID ноутбука.
     *
     * @return ідентифікатор
     */
    public int getId() {
        return id;
    }

    /**
     * Встановлює ID ноутбука.
     *
     * @param id новий ідентифікатор
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Повертає бренд ноутбука.
     *
     * @return назва бренду
     */
    public String getBrand() {
        return brand;
    }

    /**
     * Встановлює бренд ноутбука.
     *
     * @param brand нова назва бренду
     */
    public void setBrand(String brand) {
        this.brand = brand;
    }

    /**
     * Повертає обсяг ОЗП.
     *
     * @return обсяг ОЗП у ГБ
     */
    public int getRamGb() {
        return ramGb;
    }

    /**
     * Встановлює обсяг ОЗП.
     *
     * @param ramGb новий обсяг ОЗП у ГБ
     */
    public void setRamGb(int ramGb) {
        this.ramGb = ramGb;
    }

    /**
     * Повертає діагональ екрана.
     *
     * @return діагональ у дюймах
     */
    public double getScreenDiagonal() {
        return screenDiagonal;
    }

    /**
     * Встановлює діагональ екрана.
     *
     * @param screenDiagonal нова діагональ у дюймах
     */
    public void setScreenDiagonal(double screenDiagonal) {
        this.screenDiagonal = screenDiagonal;
    }

    /**
     * Повертає об'єкт процесора.
     *
     * @return процесор
     */
    public Processor getProcessor() {
        return processor;
    }

    /**
     * Встановлює об'єкт процесора.
     *
     * @param processor новий процесор
     */
    public void setProcessor(Processor processor) {
        this.processor = processor;
    }
}

/**
 * Клас-сховище для роботи з масивом об'єктів, файлами (ЛР8-10) та базою даних SQLite (ЛР11).
 */
class LaptopManager {
    private Laptop[] laptops;
    private static final String DB_URL = "jdbc:sqlite:laptops.db";

    /**
     * Ініціалізує початковий масив із 10 об'єктів та створює таблицю в БД.
     */
    public LaptopManager() {
        initDefaultArray();
        createDatabaseAndTable();
    }

    /**
     * Заповнює внутрішній масив 10 початковими об'єктами (ЛР8).
     */
    public void initDefaultArray() {
        this.laptops = new Laptop[]{
                new Laptop(1, "ASUS", 16, 15.6, new Processor("Intel Core i5", 2.5)),
                new Laptop(2, "Lenovo", 8, 14.0, new Processor("AMD Ryzen 5", 2.1)),
                new Laptop(3, "Apple", 16, 13.3, new Processor("Apple M2", 3.5)),
                new Laptop(4, "Dell", 32, 17.3, new Processor("Intel Core i7", 3.8)),
                new Laptop(5, "HP", 8, 15.6, new Processor("Intel Core i3", 2.0)),
                new Laptop(6, "Acer", 16, 16.0, new Processor("AMD Ryzen 7", 3.2)),
                new Laptop(7, "MSI", 64, 17.0, new Processor("Intel Core i9", 4.2)),
                new Laptop(8, "Samsung", 16, 13.3, new Processor("Intel Core i5", 2.6)),
                new Laptop(9, "Huawei", 8, 14.2, new Processor("AMD Ryzen 5", 2.3)),
                new Laptop(10, "Gigabyte", 32, 15.6, new Processor("Intel Core i7", 3.6))
        };
    }

    /**
     * Повертає поточний масив ноутбуків.
     *
     * @return масив об'єктів Laptop
     */
    public Laptop[] getLaptops() {
        return laptops;
    }

    /**
     * Модифікує вибраний елемент масиву за індексом (ЛР8).
     *
     * @param index     індекс елемента в масиві
     * @param brand     новий бренд
     * @param ram       новий обсяг ОЗП
     * @param diagonal  нова діагональ екрана
     * @param procModel нова модель процесора
     * @param procFreq  нова частота процесора
     */
    public void modifyElement(int index, String brand, int ram, double diagonal, String procModel, double procFreq) {
        if (index >= 0 && index < laptops.length) {
            laptops[index].setBrand(brand);
            laptops[index].setRamGb(ram);
            laptops[index].setScreenDiagonal(diagonal);
            laptops[index].setProcessor(new Processor(procModel, procFreq));
        }
    }

    /**
     * Сортує масив за зростанням обсягу ОЗП (ЛР8).
     */
    public void sortByRamAsc() {
        Arrays.sort(laptops, Comparator.comparingInt(Laptop::getRamGb));
    }

    /**
     * Сортує масив за спаданням обсягу ОЗП (ЛР8).
     */
    public void sortByRamDesc() {
        Arrays.sort(laptops, Comparator.comparingInt(Laptop::getRamGb).reversed());
    }

    /**
     * Сортує масив за зростанням назви бренду (ЛР9).
     */
    public void sortByBrandAsc() {
        Arrays.sort(laptops, Comparator.comparing(Laptop::getBrand, String.CASE_INSENSITIVE_ORDER));
    }

    /**
     * Сортує масив за спаданням назви бренду (ЛР9).
     */
    public void sortByBrandDesc() {
        Arrays.sort(laptops, Comparator.comparing(Laptop::getBrand, String.CASE_INSENSITIVE_ORDER).reversed());
    }

    /**
     * Фільтрує об'єкти за мінімальним обсягом ОЗП (ЛР8).
     *
     * @param minRam мінімальний поріг ОЗП
     * @return відфільтрований масив ноутбуків
     */
    public Laptop[] filterByMinRam(int minRam) {
        return Arrays.stream(laptops)
                .filter(l -> l.getRamGb() >= minRam)
                .toArray(Laptop[]::new);
    }

    /**
     * Фільтрує об'єкти за регулярним виразом для текстового поля бренду (ЛР9).
     *
     * @param regex регулярний вираз
     * @return відфільтрований масив ноутбуків
     */
    public Laptop[] filterByBrandRegex(String regex) {
        return Arrays.stream(laptops)
                .filter(l -> l.getBrand().matches(regex))
                .toArray(Laptop[]::new);
    }

    /**
     * Формує рядок із інформацією про ноутбуки з найменшим та найбільшим ОЗП (ЛР9).
     *
     * @return текстовий звіт про мін/макс значення
     */
    public String getMinMaxRamSummary() {
        if (laptops.length == 0) {
            return "Масив порожній.";
        }
        Laptop min = laptops[0];
        Laptop max = laptops[0];
        for (Laptop l : laptops) {
            if (l.getRamGb() < min.getRamGb()) {
                min = l;
            }
            if (l.getRamGb() > max.getRamGb()) {
                max = l;
            }
        }
        return "Найменший обсяг ОЗП " + min.getRamGb() + " ГБ має " + min.getBrand() +
                ", найбільший — " + max.getRamGb() + " ГБ (" + max.getBrand() + ").";
    }

    /**
     * Зчитує об'єкти з текстового файлу у масив (ЛР10).
     *
     * @param filename шлях до текстового файлу
     * @throws IOException у разі помилки читання файлу
     */
    public void loadFromTextFile(String filename) throws IOException {
        List<Laptop> list = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int counter = 1;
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
                    list.add(new Laptop(counter++, brand, ram, diagonal, new Processor(procModel, procFreq)));
                }
            }
        }
        this.laptops = list.toArray(new Laptop[0]);
    }

    /**
     * Зберігає поточний масив у текстовий файл для подальшого тестування.
     *
     * @param filename шлях до текстового файлу
     * @throws IOException у разі помилки запису
     */
    public void saveToTextFile(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Laptop l : laptops) {
                writer.println(l.getBrand() + ";" + l.getRamGb() + ";" + l.getScreenDiagonal() + ";" +
                        l.getProcessor().getModel() + ";" + l.getProcessor().getFrequencyGHz());
            }
        }
    }

    /**
     * Записує масив об'єктів у бінарний (нетекстовий) файл (ЛР10).
     *
     * @param filename шлях до бінарного файлу
     * @throws IOException у разі помилки серіалізації
     */
    public void saveToBinaryFile(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(laptops);
        }
    }

    /**
     * Зчитує масив об'єктів із бінарного файлу (ЛР10).
     *
     * @param filename шлях до бінарного файлу
     * @throws IOException            у разі помилки читання
     * @throws ClassNotFoundException якщо клас не знайдено
     */
    public void loadFromBinaryFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            this.laptops = (Laptop[]) ois.readObject();
        }
    }

    /**
     * Створює таблицю в базі даних SQLite із ключовими полями та обмеженнями (ЛР11).
     */
    public void createDatabaseAndTable() {
        String sql = "CREATE TABLE IF NOT EXISTS laptops (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "brand TEXT NOT NULL, " +
                "ram_gb INTEGER NOT NULL CHECK(ram_gb > 0), " +
                "screen_diagonal REAL NOT NULL CHECK(screen_diagonal > 0), " +
                "processor_model TEXT NOT NULL, " +
                "processor_freq REAL NOT NULL CHECK(processor_freq > 0)" +
                ");";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("DB Init Error: " + e.getMessage());
        }
    }

    /**
     * Завантажує всі записи з БД у внутрішній масив (ЛР11).
     *
     * @throws SQLException у разі помилки запиту до БД
     */
    public void loadFromDatabase() throws SQLException {
        List<Laptop> list = new ArrayList<>();
        String sql = "SELECT * FROM laptops";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Laptop(
                        rs.getInt("id"),
                        rs.getString("brand"),
                        rs.getInt("ram_gb"),
                        rs.getDouble("screen_diagonal"),
                        new Processor(rs.getString("processor_model"), rs.getDouble("processor_freq"))
                ));
            }
        }
        this.laptops = list.toArray(new Laptop[0]);
    }

    /**
     * Додає новий запис до БД (ЛР11).
     *
     * @param laptop об'єкт ноутбука для додавання
     * @throws SQLException у разі помилки вставки
     */
    public void insertIntoDatabase(Laptop laptop) throws SQLException {
        String sql = "INSERT INTO laptops(brand, ram_gb, screen_diagonal, processor_model, processor_freq) VALUES(?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, laptop.getBrand());
            pstmt.setInt(2, laptop.getRamGb());
            pstmt.setDouble(3, laptop.getScreenDiagonal());
            pstmt.setString(4, laptop.getProcessor().getModel());
            pstmt.setDouble(5, laptop.getProcessor().getFrequencyGHz());
            pstmt.executeUpdate();
        }
        loadFromDatabase();
    }

    /**
     * Оновлює існуючий запис у БД за його ID (ЛР11).
     *
     * @param laptop оновлений об'єкт ноутбука
     * @throws SQLException у разі помилки оновлення
     */
    public void updateInDatabase(Laptop laptop) throws SQLException {
        String sql = "UPDATE laptops SET brand = ?, ram_gb = ?, screen_diagonal = ?, processor_model = ?, processor_freq = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, laptop.getBrand());
            pstmt.setInt(2, laptop.getRamGb());
            pstmt.setDouble(3, laptop.getScreenDiagonal());
            pstmt.setString(4, laptop.getProcessor().getModel());
            pstmt.setDouble(5, laptop.getProcessor().getFrequencyGHz());
            pstmt.setInt(6, laptop.getId());
            pstmt.executeUpdate();
        }
        loadFromDatabase();
    }

    /**
     * Видаляє запис із БД за його ID (ЛР11).
     *
     * @param id ідентифікатор запису
     * @throws SQLException у разі помилки видалення
     */
    public void deleteFromDatabase(int id) throws SQLException {
        String sql = "DELETE FROM laptops WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
        loadFromDatabase();
    }

    /**
     * Виконує вибірку записів із БД за умовою мінімального обсягу ОЗП (ЛР11).
     *
     * @param minRam мінімальний обсяг ОЗП
     * @throws SQLException у разі помилки вибірки
     */
    public void queryDatabaseByMinRam(int minRam) throws SQLException {
        List<Laptop> list = new ArrayList<>();
        String sql = "SELECT * FROM laptops WHERE ram_gb >= ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, minRam);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(new Laptop(
                            rs.getInt("id"),
                            rs.getString("brand"),
                            rs.getInt("ram_gb"),
                            rs.getDouble("screen_diagonal"),
                            new Processor(rs.getString("processor_model"), rs.getDouble("processor_freq"))
                    ));
                }
            }
        }
        this.laptops = list.toArray(new Laptop[0]);
    }
}

/**
 * Головне вікно графічного інтерфейсу користувача (GUI), що об'єднує ЛР8–ЛР11.
 */
public class Main extends JFrame {
    private final LaptopManager manager;
    private final DefaultTableModel tableModel;
    private final JTable table;
    private final JLabel statusLabel;

    private final JTextField brandField;
    private final JTextField ramField;
    private final JTextField diagonalField;
    private final JTextField procModelField;
    private final JTextField procFreqField;
    private final JTextField filterField;

    /**
     * Конструктор головного вікна програми.
     */
    public Main() {
        manager = new LaptopManager();

        setTitle("СП2. Облік обчислювальних пристроїв (ЛР8 - ЛР11)");
        setSize(980, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        String[] columns = {"ID", "Бренд", "ОЗП (ГБ)", "Діагональ (\")", "Процесор", "Частота (ГГц)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridLayout(2, 6, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Параметри об'єкта"));
        brandField = new JTextField();
        ramField = new JTextField();
        diagonalField = new JTextField();
        procModelField = new JTextField();
        procFreqField = new JTextField();
        filterField = new JTextField();

        formPanel.add(new JLabel("Бренд:"));
        formPanel.add(new JLabel("ОЗП (ГБ):"));
        formPanel.add(new JLabel("Діагональ:"));
        formPanel.add(new JLabel("Процесор:"));
        formPanel.add(new JLabel("Частота (ГГц):"));
        formPanel.add(new JLabel("Фільтр (ОЗП / Regex):"));

        formPanel.add(brandField);
        formPanel.add(ramField);
        formPanel.add(diagonalField);
        formPanel.add(procModelField);
        formPanel.add(procFreqField);
        formPanel.add(filterField);

        JPanel controlPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Операції (Масив / Рядки / Файли / БД)"));

        JButton btnInitArray = new JButton("Скинути масив (10 ел.)");
        JButton btnModifyArray = new JButton("Змінити обраний у масиві");
        JButton btnSortRamAsc = new JButton("Сорт. ОЗП (зрост.)");
        JButton btnSortRamDesc = new JButton("Сорт. ОЗП (спад.)");

        JButton btnSortBrandAsc = new JButton("Сорт. Бренд (А-Я)");
        JButton btnSortBrandDesc = new JButton("Сорт. Бренд (Я-А)");
        JButton btnFilterRam = new JButton("Фільтр ОЗП >=");
        JButton btnFilterRegex = new JButton("Фільтр Бренд (Regex)");

        JButton btnMinMax = new JButton("Мін/Макс ОЗП");
        JButton btnSaveTxt = new JButton("Зберегти в TXT");
        JButton btnLoadTxt = new JButton("Завантажити з TXT");
        JButton btnSaveBin = new JButton("Зберегти в BIN");

        JButton btnLoadBin = new JButton("Завантажити з BIN");
        JButton btnDbLoad = new JButton("БД: Переглянути всі");
        JButton btnDbAdd = new JButton("БД: Додати запис");
        JButton btnDbUpdate = new JButton("БД: Оновити обраний");

        JButton btnDbDelete = new JButton("БД: Видалити обраний");
        JButton btnDbFilter = new JButton("БД: Вибірка ОЗП >=");

        controlPanel.add(btnInitArray);
        controlPanel.add(btnModifyArray);
        controlPanel.add(btnSortRamAsc);
        controlPanel.add(btnSortRamDesc);

        controlPanel.add(btnSortBrandAsc);
        controlPanel.add(btnSortBrandDesc);
        controlPanel.add(btnFilterRam);
        controlPanel.add(btnFilterRegex);

        controlPanel.add(btnMinMax);
        controlPanel.add(btnSaveTxt);
        controlPanel.add(btnLoadTxt);
        controlPanel.add(btnSaveBin);

        controlPanel.add(btnLoadBin);
        controlPanel.add(btnDbLoad);
        controlPanel.add(btnDbAdd);
        controlPanel.add(btnDbUpdate);

        JPanel dbExtraPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 2));
        dbExtraPanel.add(btnDbDelete);
        dbExtraPanel.add(btnDbFilter);

        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.add(formPanel, BorderLayout.NORTH);
        topContainer.add(controlPanel, BorderLayout.CENTER);
        topContainer.add(dbExtraPanel, BorderLayout.SOUTH);
        add(topContainer, BorderLayout.NORTH);

        statusLabel = new JLabel("Готово до роботи.");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        add(statusLabel, BorderLayout.SOUTH);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                brandField.setText(tableModel.getValueAt(row, 1).toString());
                ramField.setText(tableModel.getValueAt(row, 2).toString());
                diagonalField.setText(tableModel.getValueAt(row, 3).toString());
                procModelField.setText(tableModel.getValueAt(row, 4).toString());
                procFreqField.setText(tableModel.getValueAt(row, 5).toString());
            }
        });

        btnInitArray.addActionListener(e -> {
            manager.initDefaultArray();
            refreshTable(manager.getLaptops());
            statusLabel.setText("Ініціалізовано початковий масив із 10 елементів.");
        });

        btnModifyArray.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                showError("Оберіть рядок у таблиці для редагування.");
                return;
            }
            try {
                Laptop input = readFormInputs(0);
                manager.modifyElement(row, input.getBrand(), input.getRamGb(), input.getScreenDiagonal(),
                        input.getProcessor().getModel(), input.getProcessor().getFrequencyGHz());
                refreshTable(manager.getLaptops());
                statusLabel.setText("Елемент масиву [" + row + "] оновлено.");
            } catch (Exception ex) {
                showError("Помилка введення даних: " + ex.getMessage());
            }
        });

        btnSortRamAsc.addActionListener(e -> {
            manager.sortByRamAsc();
            refreshTable(manager.getLaptops());
            statusLabel.setText("Відсортовано за зростанням ОЗП.");
        });

        btnSortRamDesc.addActionListener(e -> {
            manager.sortByRamDesc();
            refreshTable(manager.getLaptops());
            statusLabel.setText("Відсортовано за спаданням ОЗП.");
        });

        btnSortBrandAsc.addActionListener(e -> {
            manager.sortByBrandAsc();
            refreshTable(manager.getLaptops());
            statusLabel.setText("Відсортовано за алфавітом бренду (А-Я).");
        });

        btnSortBrandDesc.addActionListener(e -> {
            manager.sortByBrandDesc();
            refreshTable(manager.getLaptops());
            statusLabel.setText("Відсортовано за алфавітом бренду (Я-А).");
        });

        btnFilterRam.addActionListener(e -> {
            try {
                int minRam = Integer.parseInt(filterField.getText().trim());
                refreshTable(manager.filterByMinRam(minRam));
                statusLabel.setText("Відображено об'єкти з ОЗП >= " + minRam + " ГБ.");
            } catch (NumberFormatException ex) {
                showError("Введіть ціле число у поле фільтра.");
            }
        });

        btnFilterRegex.addActionListener(e -> {
            String regex = filterField.getText().trim();
            if (regex.isEmpty()) {
                showError("Введіть регулярний вираз (наприклад, (?i)^A.*).");
                return;
            }
            try {
                refreshTable(manager.filterByBrandRegex(regex));
                statusLabel.setText("Фільтрація за регулярним виразом: " + regex);
            } catch (Exception ex) {
                showError("Некоректний регулярний вираз.");
            }
        });

        btnMinMax.addActionListener(e -> {
            String summary = manager.getMinMaxRamSummary();
            statusLabel.setText(summary);
            JOptionPane.showMessageDialog(this, summary, "Мін/Макс значення", JOptionPane.INFORMATION_MESSAGE);
        });

        btnSaveTxt.addActionListener(e -> {
            try {
                manager.saveToTextFile("laptops.txt");
                statusLabel.setText("Дані збережено у текстовий файл laptops.txt.");
            } catch (IOException ex) {
                showError("Помилка запису TXT: " + ex.getMessage());
            }
        });

        btnLoadTxt.addActionListener(e -> {
            try {
                manager.loadFromTextFile("laptops.txt");
                refreshTable(manager.getLaptops());
                statusLabel.setText("Дані зчитано з текстового файлу laptops.txt.");
            } catch (IOException ex) {
                showError("Помилка читання TXT: " + ex.getMessage());
            }
        });

        btnSaveBin.addActionListener(e -> {
            try {
                manager.saveToBinaryFile("sorted_laptops.dat");
                statusLabel.setText("Масив серіалізовано у бінарний файл sorted_laptops.dat.");
            } catch (IOException ex) {
                showError("Помилка запису BIN: " + ex.getMessage());
            }
        });

        btnLoadBin.addActionListener(e -> {
            try {
                manager.loadFromBinaryFile("sorted_laptops.dat");
                refreshTable(manager.getLaptops());
                statusLabel.setText("Дані відновлено з бінарного файлу sorted_laptops.dat.");
            } catch (Exception ex) {
                showError("Помилка читання BIN: " + ex.getMessage());
            }
        });

        btnDbLoad.addActionListener(e -> {
            try {
                manager.loadFromDatabase();
                refreshTable(manager.getLaptops());
                statusLabel.setText("Завантажено записи з бази даних SQLite.");
            } catch (SQLException ex) {
                showError("Помилка БД: " + ex.getMessage());
            }
        });

        btnDbAdd.addActionListener(e -> {
            try {
                Laptop laptop = readFormInputs(0);
                manager.insertIntoDatabase(laptop);
                refreshTable(manager.getLaptops());
                statusLabel.setText("Новий запис додано до БД.");
            } catch (Exception ex) {
                showError("Помилка додавання в БД: " + ex.getMessage());
            }
        });

        btnDbUpdate.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                showError("Оберіть запис у таблиці для оновлення в БД.");
                return;
            }
            try {
                int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                Laptop laptop = readFormInputs(id);
                manager.updateInDatabase(laptop);
                refreshTable(manager.getLaptops());
                statusLabel.setText("Запис ID=" + id + " оновлено в БД.");
            } catch (Exception ex) {
                showError("Помилка оновлення БД: " + ex.getMessage());
            }
        });

        btnDbDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                showError("Оберіть запис у таблиці для видалення з БД.");
                return;
            }
            try {
                int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                manager.deleteFromDatabase(id);
                refreshTable(manager.getLaptops());
                statusLabel.setText("Запис ID=" + id + " видалено з БД.");
            } catch (SQLException ex) {
                showError("Помилка видалення з БД: " + ex.getMessage());
            }
        });

        btnDbFilter.addActionListener(e -> {
            try {
                int minRam = Integer.parseInt(filterField.getText().trim());
                manager.queryDatabaseByMinRam(minRam);
                refreshTable(manager.getLaptops());
                statusLabel.setText("SQL-вибірка з БД: ОЗП >= " + minRam + " ГБ.");
            } catch (Exception ex) {
                showError("Помилка SQL-вибірки: " + ex.getMessage());
            }
        });

        refreshTable(manager.getLaptops());
    }

    /**
     * Зчитує та валідує дані з полів форми введення.
     *
     * @param id ідентифікатор об'єкта
     * @return створений об'єкт Laptop
     */
    private Laptop readFormInputs(int id) {
        String brand = brandField.getText().trim();
        int ram = Integer.parseInt(ramField.getText().trim());
        double diagonal = Double.parseDouble(diagonalField.getText().trim().replace(',', '.'));
        String procModel = procModelField.getText().trim();
        double procFreq = Double.parseDouble(procFreqField.getText().trim().replace(',', '.'));
        if (brand.isEmpty() || procModel.isEmpty()) {
            throw new IllegalArgumentException("Текстові поля не можуть бути порожніми.");
        }
        return new Laptop(id, brand, ram, diagonal, new Processor(procModel, procFreq));
    }

    /**
     * Оновлює дані у компоненті JTable.
     *
     * @param data масив об'єктів для відображення
     */
    private void refreshTable(Laptop[] data) {
        tableModel.setRowCount(0);
        for (Laptop l : data) {
            tableModel.addRow(new Object[]{
                    l.getId(),
                    l.getBrand(),
                    l.getRamGb(),
                    l.getScreenDiagonal(),
                    l.getProcessor().getModel(),
                    l.getProcessor().getFrequencyGHz()
            });
        }
    }

    /**
     * Відображає діалогове вікно з повідомленням про помилку.
     *
     * @param message текст помилки
     */
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Помилка", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}