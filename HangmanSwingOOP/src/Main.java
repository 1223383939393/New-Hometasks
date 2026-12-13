import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    private final HangmanModel model;
    private final GallowsPane gallowsPane;
    private final JLabel wordLabel;
    private final JLabel errorsLabel;
    private final JLabel wrongLettersLabel;
    private final JTextField inputField;
    private final JButton guessButton;

    public Main() {
        super("Сафаров — Виселица");
        this.model = new HangmanModel();
        this.gallowsPane = new GallowsPane();
        this.wordLabel = new JLabel("", SwingConstants.CENTER);
        this.errorsLabel = new JLabel("");
        this.wrongLettersLabel = new JLabel("");
        this.inputField = new JTextField(3);
        this.guessButton = new JButton("Угадать");

        initUI();
        updateView();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(580, 390);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        add(gallowsPane, BorderLayout.WEST);

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

        wordLabel.setFont(new Font("Monospaced", Font.BOLD, 24));
        wordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        errorsLabel.setFont(new Font("SansSerif", Font.PLAIN, 15));
        errorsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        wrongLettersLabel.setFont(new Font("SansSerif", Font.PLAIN, 15));
        wrongLettersLabel.setForeground(new Color(180, 40, 40));
        wrongLettersLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        inputPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        inputPanel.add(new JLabel("Введите букву:"));
        inputField.setFont(new Font("SansSerif", Font.BOLD, 16));
        inputField.setHorizontalAlignment(JTextField.CENTER);
        inputPanel.add(inputField);
        inputPanel.add(guessButton);

        rightPanel.add(wordLabel);
        rightPanel.add(Box.createVerticalStrut(20));
        rightPanel.add(errorsLabel);
        rightPanel.add(Box.createVerticalStrut(8));
        rightPanel.add(wrongLettersLabel);
        rightPanel.add(Box.createVerticalStrut(25));
        rightPanel.add(inputPanel);

        add(rightPanel, BorderLayout.CENTER);

        JButton newGameButton = new JButton("Новая игра");
        newGameButton.setFont(new Font("SansSerif", Font.PLAIN, 15));
        newGameButton.addActionListener(e -> resetGame());
        add(newGameButton, BorderLayout.SOUTH);

        guessButton.addActionListener(e -> processGuess());
        inputField.addActionListener(e -> processGuess());
    }

    private void processGuess() {
        String text = inputField.getText().trim();
        inputField.setText("");
        inputField.requestFocus();

        try {
            if (text.isEmpty()) {
                throw new InvalidGuessException("Поле ввода пустое! Введите одну русскую букву.");
            }
            if (text.length() > 1) {
                throw new InvalidGuessException("Нужно ввести только ОДНУ букву!");
            }

            model.guess(text.charAt(0));
            updateView();

            if (model.isWon()) {
                inputField.setEnabled(false);
                guessButton.setEnabled(false);
                JOptionPane.showMessageDialog(this,
                        "Поздравляем! Вы угадали слово: " + model.getSecretWord(),
                        "Победа!", JOptionPane.INFORMATION_MESSAGE);
            } else if (model.isLost()) {
                inputField.setEnabled(false);
                guessButton.setEnabled(false);
                JOptionPane.showMessageDialog(this,
                        "Вы проиграли! Загаданное слово: " + model.getSecretWord(),
                        "Поражение", JOptionPane.ERROR_MESSAGE);
            }
        } catch (InvalidGuessException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Ошибка ввода", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void updateView() {
        wordLabel.setText(model.getMaskedWord());
        int err = model.getErrors();
        int max = model.getMaxErrors();
        int left = Math.max(0, max - err);
        errorsLabel.setText("Ошибок: " + err + " из " + max + " (осталось: " + left + ")");
        wrongLettersLabel.setText("Буквы, которых нет в слове: " + model.getWrongLettersString());
        gallowsPane.setErrors(err);
    }

    private void resetGame() {
        model.reset();
        inputField.setEnabled(true);
        guessButton.setEnabled(true);
        inputField.setText("");
        inputField.requestFocus();
        updateView();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
