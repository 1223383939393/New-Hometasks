import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class BaseConverter extends JFrame {

    private JComboBox<String> fromBaseBox;
    private JComboBox<String> toBaseBox;
    private JLabel inputLabel;
    private JLabel outputLabel;
    private String currentInput = "0";
    private final Map<String, JButton> digitButtons = new HashMap<>();

    public BaseConverter() {
        setTitle("Перевод систем счисления");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 560);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- ВЕРХНЯЯ ПАНЕЛЬ (Выбор систем счисления и поля вывода) ---
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        String[] bases = {
            "Двоичная (2)",
            "Восьмеричная (8)",
            "Десятичная (10)",
            "Шестнадцатеричная (16)"
        };

        // Строка "Из системы:"
        JPanel fromRow = new JPanel(new BorderLayout(5, 0));
        fromRow.add(new JLabel("Из системы: "), BorderLayout.WEST);
        fromBaseBox = new JComboBox<>(bases);
        fromRow.add(fromBaseBox, BorderLayout.CENTER);

        // Поле ввода
        inputLabel = new JLabel("0", SwingConstants.RIGHT);
        inputLabel.setFont(new Font("Consolas", Font.BOLD, 24));
        inputLabel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        inputLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        inputLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        // Строка "В систему:"
        JPanel toRow = new JPanel(new BorderLayout(5, 0));
        toRow.add(new JLabel("В систему:  "), BorderLayout.WEST);
        toBaseBox = new JComboBox<>(bases);
        toRow.add(toBaseBox, BorderLayout.CENTER);

        // Поле результата
        outputLabel = new JLabel("0", SwingConstants.RIGHT);
        outputLabel.setFont(new Font("Consolas", Font.BOLD, 24));
        outputLabel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        outputLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        outputLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        topPanel.add(fromRow);
        topPanel.add(Box.createVerticalStrut(5));
        topPanel.add(inputLabel);
        topPanel.add(Box.createVerticalStrut(10));
        topPanel.add(toRow);
        topPanel.add(Box.createVerticalStrut(5));
        topPanel.add(outputLabel);

        add(topPanel, BorderLayout.NORTH);

        // --- НИЖНЯЯ ПАНЕЛЬ (Клавиатура 6x3 как на картинке) ---
        JPanel keyboardPanel = new JPanel(new GridLayout(6, 3, 6, 6));
        keyboardPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        String[] keys = {
            "A", "B", "C",
            "D", "E", "F",
            "7", "8", "9",
            "4", "5", "6",
            "1", "2", "3",
            "C_CLEAR", "<-", "0"
        };

        for (String key : keys) {
            String btnText = key.equals("C_CLEAR") ? "C" : key;
            JButton btn = new JButton(btnText);
            btn.setFont(new Font("Arial", Font.BOLD, 16));
            btn.setFocusPainted(false);

            if (key.equals("C_CLEAR")) {
                // Очистка
                btn.addActionListener(e -> {
                    currentInput = "0";
                    updateDisplayAndConvert();
                });
            } else if (key.equals("<-")) {
                // Удаление последнего символа (Backspace)
                btn.addActionListener(e -> {
                    if (currentInput.length() > 1) {
                        currentInput = currentInput.substring(0, currentInput.length() - 1);
                    } else {
                        currentInput = "0";
                    }
                    updateDisplayAndConvert();
                });
            } else {
                // Цифры и буквы A-F
                digitButtons.put(key, btn);
                btn.addActionListener(e -> {
                    if (currentInput.equals("0")) {
                        currentInput = key;
                    } else {
                        currentInput += key;
                    }
                    updateDisplayAndConvert();
                });
            }

            keyboardPanel.add(btn);
        }

        add(keyboardPanel, BorderLayout.CENTER);

        // --- ОБРАБОТЧИКИ СМЕНЫ СИСТЕМЫ СЧИСЛЕНИЯ ---
        fromBaseBox.addActionListener(e -> {
            currentInput = "0"; // Сбрасываем ввод, чтобы избежать некорректных символов
            updateButtonsState();
            updateDisplayAndConvert();
        });

        toBaseBox.addActionListener(e -> updateDisplayAndConvert());

        // Инициализация начального состояния (Двоичная система)
        updateButtonsState();
        updateDisplayAndConvert();
    }

    // Получает основание системы (2, 8, 10 или 16) из выбранного пункта списка
    private int getSelectedBase(JComboBox<String> comboBox) {
        int index = comboBox.getSelectedIndex();
        switch (index) {
            case 0: return 2;
            case 1: return 8;
            case 2: return 10;
            case 3: return 16;
            default: return 10;
        }
    }

    // Блокирует кнопки, которые не входят в выбранную систему счисления
    private void updateButtonsState() {
        int base = getSelectedBase(fromBaseBox);
        for (Map.Entry<String, JButton> entry : digitButtons.entrySet()) {
            String symbol = entry.getKey();
            int digitValue = Character.digit(symbol.charAt(0), 16);
            entry.getValue().setEnabled(digitValue < base);
        }
    }

    // Переводит число и обновляет текст на экране
    private void updateDisplayAndConvert() {
        inputLabel.setText(currentInput);
        int fromBase = getSelectedBase(fromBaseBox);
        int toBase = getSelectedBase(toBaseBox);

        try {
            // Используем Long, чтобы помещались длинные двоичные числа
            long decimalValue = Long.parseLong(currentInput, fromBase);
            String result = Long.toString(decimalValue, toBase).toUpperCase();
            outputLabel.setText(result);
        } catch (NumberFormatException ex) {
            outputLabel.setText("Переполнение");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BaseConverter().setVisible(true));
    }
}
