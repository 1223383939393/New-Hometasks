import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;

public class Main {
    private static String current = "0";
    private static double firstNum = 0;
    private static String operator = "";
    private static boolean resetOnNextDigit = false;
    private static final LinkedList<String> history = new LinkedList<>();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Калькулятор");
        frame.setSize(580, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        // Верхний экран вывода числа
        JLabel display = new JLabel("0", SwingConstants.RIGHT);
        display.setFont(new Font("Consolas", Font.BOLD, 32));
        display.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 10, 0, 10),
                BorderFactory.createLineBorder(Color.GRAY)
        ));
        display.setPreferredSize(new Dimension(560, 60));
        frame.add(display, BorderLayout.NORTH);

        // Левая панель: кнопки калькулятора
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 5));

        JPanel grid = new JPanel(new GridLayout(5, 4, 5, 5));
        String[] buttons = {
                "C", "<-", "%", "√",
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
        };

        // Правая панель: история (последние 10 действий)
        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        rightPanel.setPreferredSize(new Dimension(210, 380));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 10, 10));

        rightPanel.add(new JLabel("История (последние 10)"), BorderLayout.NORTH);
        JTextArea historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        rightPanel.add(new JScrollPane(historyArea), BorderLayout.CENTER);

        JButton clearHistoryBtn = new JButton("Стереть историю");
        clearHistoryBtn.addActionListener(e -> {
            history.clear();
            historyArea.setText("");
        });
        rightPanel.add(clearHistoryBtn, BorderLayout.SOUTH);

        // Вспомогательная функция добавления в историю (максимум 10 записей)
        java.util.function.Consumer<String> addHistory = record -> {
            if (history.size() == 10) {
                history.removeFirst();
            }
            history.addLast(record);
            historyArea.setText(String.join("\n", history));
        };

        // Обработка нажатий кнопок
        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 16));
            btn.setFocusPainted(false);

            btn.addActionListener(e -> {
                if (text.matches("[0-9]")) {
                    if (current.equals("0") || resetOnNextDigit) {
                        current = text;
                        resetOnNextDigit = false;
                    } else {
                        current += text;
                    }
                } else if (text.equals(".")) {
                    if (resetOnNextDigit) {
                        current = "0.";
                        resetOnNextDigit = false;
                    } else if (!current.contains(".")) {
                        current += ".";
                    }
                } else if (text.equals("C")) {
                    current = "0";
                    firstNum = 0;
                    operator = "";
                } else if (text.equals("<-")) {
                    if (!resetOnNextDigit) {
                        current = current.length() > 1 ? current.substring(0, current.length() - 1) : "0";
                    }
                } else if (text.equals("√")) {
                    double val = Double.parseDouble(current);
                    if (val < 0) {
                        current = "Ошибка";
                    } else {
                        double res = Math.sqrt(val);
                        String resStr = formatNum(res);
                        addHistory.accept("√(" + formatNum(val) + ") = " + resStr);
                        current = resStr;
                    }
                    resetOnNextDigit = true;
                } else if (text.equals("%")) {
                    double val = Double.parseDouble(current);
                    double res = val / 100.0;
                    String resStr = formatNum(res);
                    addHistory.accept(formatNum(val) + "% = " + resStr);
                    current = resStr;
                    resetOnNextDigit = true;
                } else if (text.equals("=")) {
                    if (!operator.isEmpty()) {
                        double secondNum = Double.parseDouble(current);
                        double res = calculate(firstNum, secondNum, operator);
                        if (Double.isNaN(res) || Double.isInfinite(res)) {
                            current = "Ошибка";
                        } else {
                            String resStr = formatNum(res);
                            addHistory.accept(formatNum(firstNum) + " " + operator + " " + formatNum(secondNum) + " = " + resStr);
                            current = resStr;
                        }
                        operator = "";
                        resetOnNextDigit = true;
                    }
                } else {
                    // Операции +, -, *, /
                    firstNum = Double.parseDouble(current);
                    operator = text;
                    resetOnNextDigit = true;
                }
                display.setText(current);
            });
            grid.add(btn);
        }

        // Нижняя кнопка возведения в степень
        JButton powBtn = new JButton("x^y (возвести в степень)");
        powBtn.setFont(new Font("Arial", Font.BOLD, 14));
        powBtn.setPreferredSize(new Dimension(300, 40));
        powBtn.addActionListener(e -> {
            firstNum = Double.parseDouble(current);
            operator = "^";
            resetOnNextDigit = true;
        });

        leftPanel.add(grid, BorderLayout.CENTER);
        leftPanel.add(powBtn, BorderLayout.SOUTH);

        frame.add(leftPanel, BorderLayout.CENTER);
        frame.add(rightPanel, BorderLayout.EAST);
        frame.setVisible(true);
    }

    private static double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return b == 0 ? Double.NaN : a / b;
            case "^": return Math.pow(a, b);
            default: return b;
        }
    }

    // Убирает лишний ".0" у целых чисел (например, 5.0 -> 5)
    private static String formatNum(double num) {
        if (num == (long) num) {
            return String.format("%d", (long) num);
        }
        return String.valueOf(Math.round(num * 100000.0) / 100000.0);
    }
}
