import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

class ExpressionCalculator {
    private double x;
    private double a;
    private double c;

    public ExpressionCalculator() {
        this.x = 1.0;
        this.a = 2.0;
        this.c = 1.5;
    }

    public ExpressionCalculator(double x, double a, double c) {
        this.x = x;
        this.a = a;
        this.c = c;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    public double getC() {
        return c;
    }

    public void setC(double c) {
        this.c = c;
    }

    public boolean isValidDomain() {
        return isValidDomain(this.x, this.a, this.c);
    }

    public static boolean isValidDomain(double x, double a, double c) {
        double underRoot1 = Math.exp(x) - Math.pow(Math.cos(Math.pow(x, 2) * Math.pow(a, 5)), 4);
        double underRoot2 = Math.abs(a + x * Math.pow(c, 4));
        double denominator = Math.exp(Math.sqrt(underRoot2));
        return underRoot1 >= 0 && underRoot2 >= 0 && denominator != 0 && !Double.isInfinite(denominator);
    }

    public double calculate() {
        return calculateStatic(this.x, this.a, this.c);
    }

    public static double calculateStatic(double x, double a, double c) {
        if (!isValidDomain(x, a, c)) {
            return Double.NaN;
        }
        double underRoot1 = Math.exp(x) - Math.pow(Math.cos(Math.pow(x, 2) * Math.pow(a, 5)), 4);
        double underRoot2 = Math.abs(a + x * Math.pow(c, 4));
        double denominator = Math.exp(Math.sqrt(underRoot2));
        double numerator = Math.sqrt(underRoot1) + Math.pow(Math.atan(a - Math.pow(x, 5)), 4);
        return numerator / denominator;
    }
}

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
        return shortFormat ? model : getInfo();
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

    public abstract String performTask(String taskName);

    public String getInfo() {
        return "Пристрій: " + brand + ", ОЗП: " + ramGb + " ГБ, Процесор: " + processor.getInfo();
    }

    public String getInfo(String prefix) {
        return prefix + " -> Пристрій: " + brand + ", ОЗП: " + ramGb + " ГБ";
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
    public String performTask(String taskName) {
        return "Стаціонарний ПК " + brand + " виконує завдання: " + taskName;
    }

    @Override
    public String getInfo() {
        return "ПК: " + brand + ", Корпус: " + caseType + ", ОЗП: " + ramGb + " ГБ, Процесор: " + processor.getInfo();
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
    public String performTask(String taskName) {
        return "Ноутбук " + brand + " виконує завдання автономно: " + taskName;
    }

    @Override
    public void chargeBattery() {
        this.batteryLevel = 100;
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public String getInfo() {
        return "Ноутбук: " + brand + ", Екран: " + screenDiagonal + "\", Заряд: " + batteryLevel + "%, ОЗП: " + ramGb + " ГБ, Процесор: " + processor.getInfo();
    }
}

public class Main extends JFrame {
    public Main() {
        setTitle("СП1. Проєкт 1 — Об'єднання ЛР1–ЛР7");
        setSize(820, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("ЛР1–3: Вираз, ОДЗ та винятки", createLab1To3Panel());
        tabs.addTab("ЛР4: Цикли (Табуляція)", createLab4Panel());
        tabs.addTab("ЛР5: Класи та методи", createLab5Panel());
        tabs.addTab("ЛР6–7: ООП, Абстракція, Інтерфейси", createLab6To7Panel());
        tabs.addTab("Про автора", createAuthorPanel());

        add(tabs);
    }

    private JPanel createLab1To3Panel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 8, 8));
        JTextField xField = new JTextField("1.0");
        JTextField aField = new JTextField("2.0");
        JTextField cField = new JTextField("1.5");
        JButton calcButton = new JButton("Обчислити L (ЛР1–3)");

        inputPanel.add(new JLabel("Введіть x (з клавіатури):"));
        inputPanel.add(xField);
        inputPanel.add(new JLabel("Параметр a:"));
        inputPanel.add(aField);
        inputPanel.add(new JLabel("Параметр c:"));
        inputPanel.add(cField);
        inputPanel.add(new JLabel(""));
        inputPanel.add(calcButton);

        JTextArea outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        calcButton.addActionListener(e -> {
            try {
                double x = Double.parseDouble(xField.getText().trim().replace(',', '.'));
                double a = Double.parseDouble(aField.getText().trim().replace(',', '.'));
                double c = Double.parseDouble(cField.getText().trim().replace(',', '.'));

                if (!ExpressionCalculator.isValidDomain(x, a, c)) {
                    outputArea.setText("ЛР2 (Перевірка ОДЗ):\nЗначення змінних не належать області допустимих значень виразу.");
                } else {
                    double result = ExpressionCalculator.calculateStatic(x, a, c);
                    outputArea.setText("ЛР1–3 (Успішне обчислення):\n" +
                            "x = " + x + ", a = " + a + ", c = " + c + "\n" +
                            "Результат L = " + result);
                }
            } catch (NumberFormatException ex) {
                outputArea.setText("ЛР3 (Обробка виняткової ситуації):\nПомилка: введено некоректне числове значення аргументу.");
            }
        });

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(outputArea), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createLab4Panel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JTextField nField = new JTextField("1", 4);
        JTextField aField = new JTextField("2.0", 6);
        JTextField cField = new JTextField("1.5", 6);
        JButton forBtn = new JButton("Цикл FOR");
        JButton whileBtn = new JButton("Цикл WHILE");

        topPanel.add(new JLabel("Варіант N:"));
        topPanel.add(nField);
        topPanel.add(new JLabel("a:"));
        topPanel.add(aField);
        topPanel.add(new JLabel("c:"));
        topPanel.add(cField);
        topPanel.add(forBtn);
        topPanel.add(whileBtn);

        JTextArea outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        forBtn.addActionListener(e -> {
            try {
                int N = Integer.parseInt(nField.getText().trim());
                double a = Double.parseDouble(aField.getText().trim().replace(',', '.'));
                double c = Double.parseDouble(cField.getText().trim().replace(',', '.'));

                double start = -10 - 2.5 * N;
                double end = 5 + 1.2 * N;
                double step = 0.5 + N / 20.0;

                StringBuilder sb = new StringBuilder("=== Обчислення циклом FOR (N = " + N + ") ===\n");
                for (double x = start; x <= end; x += step) {
                    if (!ExpressionCalculator.isValidDomain(x, a, c)) {
                        sb.append(String.format("x = %.4f -> поза ОДЗ (перехід continue)%n", x));
                        continue;
                    }
                    double res = ExpressionCalculator.calculateStatic(x, a, c);
                    sb.append(String.format("x = %.4f -> L = %.8f%n", x, res));
                }
                outputArea.setText(sb.toString());
            } catch (NumberFormatException ex) {
                outputArea.setText("Помилка: введено некоректне значення аргументу.");
            }
        });

        whileBtn.addActionListener(e -> {
            try {
                int N = Integer.parseInt(nField.getText().trim());
                double a = Double.parseDouble(aField.getText().trim().replace(',', '.'));
                double c = Double.parseDouble(cField.getText().trim().replace(',', '.'));

                double start = -10 - 2.5 * N;
                double end = 5 + 1.2 * N;
                double step = 0.5 + N / 20.0;

                StringBuilder sb = new StringBuilder("=== Обчислення циклом WHILE (N = " + N + ") ===\n");
                double x = start;
                while (x <= end) {
                    if (!ExpressionCalculator.isValidDomain(x, a, c)) {
                        sb.append(String.format("x = %.4f -> поза ОДЗ (перехід continue)%n", x));
                        x += step;
                        continue;
                    }
                    double res = ExpressionCalculator.calculateStatic(x, a, c);
                    sb.append(String.format("x = %.4f -> L = %.8f%n", x, res));
                    x += step;
                }
                outputArea.setText(sb.toString());
            } catch (NumberFormatException ex) {
                outputArea.setText("Помилка: введено некоректне значення аргументу.");
            }
        });

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(outputArea), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createLab5Panel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JTextField xField = new JTextField("2.5", 6);
        JTextField aField = new JTextField("1.5", 6);
        JTextField cField = new JTextField("1.2", 6);
        JButton demoBtn = new JButton("Продемонструвати конструктори та методи");

        topPanel.add(new JLabel("x:"));
        topPanel.add(xField);
        topPanel.add(new JLabel("a:"));
        topPanel.add(aField);
        topPanel.add(new JLabel("c:"));
        topPanel.add(cField);
        topPanel.add(demoBtn);

        JTextArea outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        demoBtn.addActionListener(e -> {
            try {
                double x = Double.parseDouble(xField.getText().trim().replace(',', '.'));
                double a = Double.parseDouble(aField.getText().trim().replace(',', '.'));
                double c = Double.parseDouble(cField.getText().trim().replace(',', '.'));

                ExpressionCalculator calcDefault = new ExpressionCalculator();
                ExpressionCalculator calcCustom = new ExpressionCalculator(x, a, c);

                StringBuilder sb = new StringBuilder();
                sb.append("1. Об'єкт через конструктор за замовчуванням (x=1.0, a=2.0, c=1.5):\n");
                sb.append("   Нестатичний метод calculate() = ").append(calcDefault.calculate()).append("\n\n");

                sb.append("2. Об'єкт через конструктор з параметрами (x=").append(x).append(", a=").append(a).append(", c=").append(c).append("):\n");
                sb.append("   Нестатичний метод calculate() = ").append(calcCustom.calculate()).append("\n\n");

                sb.append("3. Виклик статичного методу класу:\n");
                sb.append("   ExpressionCalculator.calculateStatic(...) = ").append(ExpressionCalculator.calculateStatic(x, a, c)).append("\n");

                outputArea.setText(sb.toString());
            } catch (NumberFormatException ex) {
                outputArea.setText("Помилка: введено некоректні параметри.");
            }
        });

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(outputArea), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createLab6To7Panel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JButton showHierarchyBtn = new JButton("Показати роботу класів (ЛР6–7)");
        JButton chargeLaptopBtn = new JButton("Зарядити батарею (Інтерфейс Portable)");

        topPanel.add(showHierarchyBtn);
        topPanel.add(chargeLaptopBtn);

        JTextArea outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        Processor proc1 = new Processor();
        Processor proc2 = new Processor("AMD Ryzen 7", 3.8);
        DesktopPC pc = new DesktopPC("Dell", 16, proc1, "Full-Tower");
        Laptop laptop = new Laptop("ASUS", 32, proc2, 16.0, 45);

        showHierarchyBtn.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            sb.append("=== Агрегація та перевантаження (Processor) ===\n");
            sb.append("Повний формат: ").append(proc2.getInfo()).append("\n");
            sb.append("Короткий формат: ").append(proc2.getInfo(true)).append("\n\n");

            sb.append("=== Абстрактний клас ComputingDevice та спадкоємець DesktopPC ===\n");
            sb.append(pc.getInfo()).append("\n");
            sb.append(pc.getInfo("Робоча станція")).append("\n");
            sb.append(pc.performTask("Рендеринг 3D-сцени")).append("\n\n");

            sb.append("=== Спадкоємець Laptop та інтерфейс Portable ===\n");
            sb.append(laptop.getInfo()).append("\n");
            sb.append(laptop.performTask("Компіляція проєкту")).append("\n");
            sb.append("Рівень заряду (Portable.getBatteryLevel()): ").append(laptop.getBatteryLevel()).append("%\n");

            outputArea.setText(sb.toString());
        });

        chargeLaptopBtn.addActionListener(e -> {
            laptop.chargeBattery();
            outputArea.append("\n[Інтерфейс Portable]: Батарею ноутбука заряджено до " + laptop.getBatteryLevel() + "%!\n");
            outputArea.append(laptop.getInfo() + "\n");
        });

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(outputArea), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createAuthorPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel photoLabel = new JLabel();
        photoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        photoLabel.setPreferredSize(new Dimension(200, 240));
        photoLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));

        ImageIcon icon = new ImageIcon("author.jpg");
        if (icon.getIconWidth() > 0) {
            Image scaled = icon.getImage().getScaledInstance(200, 240, Image.SCALE_SMOOTH);
            photoLabel.setIcon(new ImageIcon(scaled));
        } else {
            BufferedImage placeholder = new BufferedImage(200, 240, BufferedImage.TYPE_INT_RGB);
            Graphics2D g2 = placeholder.createGraphics();
            g2.setColor(new Color(230, 235, 245));
            g2.fillRect(0, 0, 200, 240);
            g2.setColor(new Color(70, 90, 120));
            g2.fillOval(65, 45, 70, 70);
            g2.fillRoundRect(40, 125, 120, 95, 30, 30);
            g2.setColor(Color.DARK_GRAY);
            g2.drawString("Фото автора (author.jpg)", 30, 232);
            g2.dispose();
            photoLabel.setIcon(new ImageIcon(placeholder));
        }

        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setFont(new Font("SansSerif", Font.PLAIN, 15));
        infoArea.setBackground(panel.getBackground());
        infoArea.setText(
                "ІНФОРМАЦІЯ ПРО АВТОРА ПРОЄКТУ\n\n" +
                        "ПІБ: Іваненко Іван Іванович\n" +
                        "Курс / Група: 3 курс, група КН-31\n" +
                        "Варіант завдання: №1 (Обчислювальний пристрій)\n" +
                        "Дисципліна: Програмування мовою Java\n\n" +
                        "Склад програмного пакета (СП1):\n" +
                        "• ЛР1: Лінійні обчислення математичного виразу\n" +
                        "• ЛР2: Розгалуження та перевірка ОДЗ\n" +
                        "• ЛР3: Обробка виняткових ситуацій (try-catch)\n" +
                        "• ЛР4: Циклічні алгоритми (for та while)\n" +
                        "• ЛР5: Класи, об'єкти, конструктори та статичні методи\n" +
                        "• ЛР6: Агрегація та успадкування класів\n" +
                        "• ЛР7: Абстрактні класи та інтерфейси"
        );

        panel.add(photoLabel, BorderLayout.WEST);
        panel.add(infoArea, BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}