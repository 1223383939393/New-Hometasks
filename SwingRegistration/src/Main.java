import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

public class Registration {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Регистрация");
        frame.setSize(420, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // Почта
        JTextField inpEmail = new JTextField();
        JLabel must1 = createErrorLabel("Поле обязательно для заполнения");
        panel.add(createFieldRow("Почта: *", inpEmail, must1));

        // Имя
        JTextField inpName = new JTextField();
        JLabel must2 = createErrorLabel("Поле обязательно для заполнения");
        panel.add(createFieldRow("Имя: *", inpName, must2));

        // Фамилия
        JTextField inpSurname = new JTextField();
        JLabel must3 = createErrorLabel("Поле обязательно для заполнения");
        panel.add(createFieldRow("Фамилия: *", inpSurname, must3));

        // Отчество (необязательное)
        JTextField inpSecName = new JTextField();
        JLabel must4 = createErrorLabel(" ");
        panel.add(createFieldRow("Отчество:", inpSecName, must4));

        // Пароль
        JPasswordField inpPass = new JPasswordField();
        JLabel must5 = createErrorLabel("Поле обязательно для заполнения");
        panel.add(createFieldRow("Пароль: *", inpPass, must5));

        panel.add(Box.createVerticalStrut(15));

        JButton register = new JButton("Зарегистрироваться");
        register.setAlignmentX(Component.CENTER_ALIGNMENT);
        register.setMaximumSize(new Dimension(250, 40));
        register.setEnabled(false);
        panel.add(register);

        // Метод живой проверки всех полей
        Runnable validate = () -> {
            String email = inpEmail.getText().trim();
            int atIndex = email.indexOf('@');
            boolean emailOk = atIndex > 0 && atIndex < email.length() - 1;
            must1.setText(email.isEmpty() ? "Поле обязательно для заполнения" : (emailOk ? " " : "Некорректная почта (нужен @)"));

            String name = inpName.getText().trim();
            boolean nameOk = !name.isEmpty() && isOnlyLetters(name);
            must2.setText(name.isEmpty() ? "Поле обязательно для заполнения" : (nameOk ? " " : "Вводите только буквы"));

            String surname = inpSurname.getText().trim();
            boolean surnameOk = !surname.isEmpty() && isOnlyLetters(surname);
            must3.setText(surname.isEmpty() ? "Поле обязательно для заполнения" : (surnameOk ? " " : "Вводите только буквы"));

            String secName = inpSecName.getText().trim();
            boolean secNameOk = secName.isEmpty() || isOnlyLetters(secName);
            must4.setText(secNameOk ? " " : "Вводите только буквы");

            String pass = new String(inpPass.getPassword());
            boolean hasUpper = false, hasLower = false, hasDigit = false, hasRussian = false;
            for (char c : pass.toCharArray()) {
                if (Character.isUpperCase(c)) hasUpper = true;
                if (Character.isLowerCase(c)) hasLower = true;
                if (Character.isDigit(c)) hasDigit = true;
                if ((c >= 'А' && c <= 'я') || c == 'Ё' || c == 'ё') hasRussian = true;
            }
            boolean passOk = pass.length() >= 8 && hasUpper && hasLower && hasDigit && !hasRussian;
            must5.setText(pass.isEmpty() ? "Поле обязательно для заполнения"
                    : (passOk ? " " : "Мин. 8 симв., A-Z, a-z, 0-9, без русских букв"));

            register.setEnabled(emailOk && nameOk && surnameOk && secNameOk && passOk);
        };

        // Вешаем слушатель на ввод текста в каждое поле
        DocumentListener listener = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { validate.run(); }
            public void removeUpdate(DocumentEvent e) { validate.run(); }
            public void changedUpdate(DocumentEvent e) { validate.run(); }
        };

        inpEmail.getDocument().addDocumentListener(listener);
        inpName.getDocument().addDocumentListener(listener);
        inpSurname.getDocument().addDocumentListener(listener);
        inpSecName.getDocument().addDocumentListener(listener);
        inpPass.getDocument().addDocumentListener(listener);

        // Окно при успешной регистрации (как на 3 странице)
        register.addActionListener(e -> {
            String fullName = (inpSurname.getText().trim() + " " + inpName.getText().trim() + " " + inpSecName.getText().trim()).trim();
            JOptionPane.showMessageDialog(frame, "Пользователь: " + fullName, "Успешная регистрация", JOptionPane.INFORMATION_MESSAGE);
        });

        frame.add(panel);
        frame.setVisible(true);
    }

    private static boolean isOnlyLetters(String str) {
        for (char c : str.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }

    private static JLabel createErrorLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.RED);
        label.setFont(new Font("Arial", Font.PLAIN, 11));
        return label;
    }

    private static JPanel createFieldRow(String title, JComponent field, JLabel errorLabel) {
        JPanel row = new JPanel(new BorderLayout(10, 2));
        row.setMaximumSize(new Dimension(380, 55));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setPreferredSize(new Dimension(90, 25));
        row.add(titleLabel, BorderLayout.WEST);

        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        errorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        right.add(field);
        right.add(errorLabel);

        row.add(right, BorderLayout.CENTER);
        return row;
    }
}
