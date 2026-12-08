import javax.swing.*;
import java.awt.*;

public class CurrencyConverter {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Конвертер валют");
        frame.setSize(300, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(5, 5));

        // 0: RUB, 1: USD, 2: EUR, 3: GBP, 4: CNY
        String[] names = {"RUB", "USD", "EUR", "GBP", "CNY"};
        double[][] rates = {
            {1.0,   0.01, 0.01, 0.01, 0.08}, // из RUB
            {83.04, 1.0,  0.92, 0.77, 6.66}, // из USD
            {90.57, 1.08, 1.0,  0.83, 7.21}, // из EUR
            {108.19, 1.3, 1.2,  1.0,  8.64}, // из GBP
            {12.43, 0.15, 0.14, 0.12, 1.0}   // из CNY
        };

        JPanel top = new JPanel(new GridLayout(4, 1, 5, 5));
        JComboBox<String> fromBox = new JComboBox<>(names);
        JLabel inputLabel = new JLabel("0", SwingConstants.RIGHT);
        JComboBox<String> toBox = new JComboBox<>(names);
        toBox.setSelectedIndex(1); // по умолчанию USD
        JLabel outputLabel = new JLabel("0", SwingConstants.RIGHT);

        inputLabel.setFont(new Font("Arial", Font.BOLD, 20));
        outputLabel.setFont(new Font("Arial", Font.BOLD, 20));

        top.add(fromBox);
        top.add(inputLabel);
        top.add(toBox);
        top.add(outputLabel);

        // Пересчёт суммы
        Runnable calc = () -> {
            double val = Double.parseDouble(inputLabel.getText().replace(',', '.'));
            double res = val * rates[fromBox.getSelectedIndex()][toBox.getSelectedIndex()];
            outputLabel.setText(String.format("%.2f", res));
        };

        fromBox.addActionListener(e -> calc.run());
        toBox.addActionListener(e -> calc.run());

        // Кнопки калькулятора
        JPanel buttonsPanel = new JPanel(new GridLayout(4, 3, 5, 5));
        String[] keys = {"7", "8", "9", "4", "5", "6", "1", "2", "3", ".", "0", "C"};

        for (String key : keys) {
            JButton btn = new JButton(key);
            btn.addActionListener(e -> {
                String text = inputLabel.getText();
                if (key.equals("C")) {
                    inputLabel.setText("0");
                } else if (key.equals(".")) {
                    if (!text.contains(".")) inputLabel.setText(text + ".");
                } else {
                    inputLabel.setText(text.equals("0") ? key : text + key);
                }
                calc.run();
            });
            buttonsPanel.add(btn);
        }

        frame.add(top, BorderLayout.NORTH);
        frame.add(buttonsPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
