import javax.swing.*;
import java.awt.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Подсчет разницы времени");
        frame.setSize(380, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] items = {
                "Только дата (дд.мм.гггг)",
                "Дата + время (дд.мм.гггг чч:мм)",
                "Только время (чч:мм)"
        };
        JComboBox<String> mode = new JComboBox<>(items);
        mode.setMaximumSize(new Dimension(350, 30));

        JLabel fromLabel = new JLabel("От (дата):");
        JTextField inpFrom = new JTextField();
        inpFrom.setMaximumSize(new Dimension(350, 30));

        JLabel toLabel = new JLabel("До (дата):");
        JTextField inpTo = new JTextField();
        inpTo.setMaximumSize(new Dimension(350, 30));

        JButton countBtn = new JButton("Рассчитать разницу");
        countBtn.setMaximumSize(new Dimension(350, 35));

        JLabel example = new JLabel("Пример: 01.01.2025");
        example.setFont(new Font("Arial", Font.ITALIC, 12));

        JTextArea output = new JTextArea();
        output.setEditable(false);

        // При смене режима меняем только текст подсказок
        mode.addActionListener(e -> {
            int i = mode.getSelectedIndex();
            if (i == 0) {
                fromLabel.setText("От (дата):");
                toLabel.setText("До (дата):");
                example.setText("Пример: 01.01.2025");
            } else if (i == 1) {
                fromLabel.setText("От (дата+время):");
                toLabel.setText("До (дата+время):");
                example.setText("Пример: 01.01.2025 14:30");
            } else {
                fromLabel.setText("От (время):");
                toLabel.setText("До (время):");
                example.setText("Пример: 09:00");
            }
        });

        // Расчет по кнопке
        countBtn.addActionListener(e -> {
            String s1 = inpFrom.getText().trim();
            String s2 = inpTo.getText().trim();

            if (s1.isEmpty() || s2.isEmpty()) {
                output.setText("Ошибка: Заполните оба поля.");
                return;
            }

            try {
                int i = mode.getSelectedIndex();
                if (i == 0) {
                    DateTimeFormatter f = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                    LocalDate d1 = LocalDate.parse(s1, f);
                    LocalDate d2 = LocalDate.parse(s2, f);

                    long days = Math.abs(ChronoUnit.DAYS.between(d1, d2));
                    Period p = Period.between(d1.isBefore(d2) ? d1 : d2, d1.isBefore(d2) ? d2 : d1);

                    output.setText("Всего дней: " + days + "\n" +
                            "Недель: " + (days / 7) + " (остаток " + (days % 7) + " дн.)\n" +
                            "Это " + p.getYears() + " г. " + p.getMonths() + " мес. " + p.getDays() + " дн.");

                } else if (i == 1) {
                    DateTimeFormatter f = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
                    LocalDateTime dt1 = LocalDateTime.parse(s1, f);
                    LocalDateTime dt2 = LocalDateTime.parse(s2, f);

                    Duration dur = Duration.between(dt1, dt2).abs();
                    output.setText("Всего: " + dur.toDays() + " дн. " + dur.toHoursPart() + " ч. " + dur.toMinutesPart() + " мин.\n" +
                            "Всего часов: " + dur.toHours() + "\n" +
                            "Всего минут: " + dur.toMinutes() + "\n" +
                            "Всего секунд: " + dur.getSeconds());

                } else {
                    DateTimeFormatter f = DateTimeFormatter.ofPattern("HH:mm");
                    LocalTime t1 = LocalTime.parse(s1, f);
                    LocalTime t2 = LocalTime.parse(s2, f);

                    long min = ChronoUnit.MINUTES.between(t1, t2);
                    if (min < 0) min += 24 * 60; // если через полночь

                    output.setText("Разница: " + (min / 60) + " ч. " + (min % 60) + " мин.\n" +
                            "Всего минут: " + min + "\n" +
                            "Всего секунд: " + (min * 60));
                }
            } catch (Exception ex) {
                output.setText("Ошибка: Неверный формат. " + example.getText());
            }
        });

        panel.add(mode);
        panel.add(fromLabel);
        panel.add(inpFrom);
        panel.add(toLabel);
        panel.add(inpTo);
        panel.add(Box.createVerticalStrut(10));
        panel.add(countBtn);
        panel.add(example);
        panel.add(Box.createVerticalStrut(10));
        panel.add(new JScrollPane(output));

        frame.add(panel);
        frame.setVisible(true);
    }
}
