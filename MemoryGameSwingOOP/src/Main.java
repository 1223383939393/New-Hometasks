import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class Main extends JFrame {
    private static final Color CARD_BACK_COLOR = new Color(45, 110, 195);
    private static final Color CARD_OPEN_COLOR = Color.WHITE;
    private static final Color CARD_MATCHED_COLOR = new Color(175, 235, 175);

    private final MemoryGameModel model;
    private final JButton[] cardButtons;
    private final Map<String, ImageIcon> iconCache;

    private final JLabel movesLabel;
    private final JLabel pairsLabel;
    private final JLabel timeLabel;
    private final JLabel statusLabel;

    private Timer flipBackTimer;
    private Timer gameClockTimer;

    public Main() {
        super("Игра Найди пару - Сафаров");
        this.model = new MemoryGameModel();
        this.cardButtons = new JButton[model.getTotalCards()];
        this.iconCache = new HashMap<>();

        this.movesLabel = new JLabel("Ходов: 0");
        this.pairsLabel = new JLabel("Пары: 0/" + MemoryGameModel.TOTAL_PAIRS);
        this.timeLabel = new JLabel("Время: 00:00");
        this.statusLabel = new JLabel("Выберите карточку.", SwingConstants.CENTER);

        loadCardIcons();
        initUI();
        startTimers();
        updateView();
    }

    private void loadCardIcons() {
        int iconSize = 84;
        for (int i = 0; i < model.getTotalCards(); i++) {
            String fileName = model.getCard(i).getImageName();
            if (iconCache.containsKey(fileName)) {
                continue;
            }
            Image img = tryLoadImageFromDiskOrClasspath(fileName);
            if (img == null) {
                img = createFallbackImage(model.getCard(i).getId(), iconSize);
            } else {
                img = img.getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH);
            }
            iconCache.put(fileName, new ImageIcon(img));
        }
    }

    private Image tryLoadImageFromDiskOrClasspath(String fileName) {
        String[] candidatePaths = {
                "images/" + fileName,
                "src/images/" + fileName,
                fileName,
                "src/" + fileName
        };
        for (String path : candidatePaths) {
            File file = new File(path);
            if (file.exists() && file.isFile()) {
                try {
                    return ImageIO.read(file);
                } catch (Exception ignored) {
                }
            }
        }
        try {
            URL url = getClass().getResource("/images/" + fileName);
            if (url == null) {
                url = getClass().getResource("/" + fileName);
            }
            if (url != null) {
                return ImageIO.read(url);
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    // Резервная генерация аккуратных векторных иконок, если пользователь ещё не положил свои .png файлы
    private Image createFallbackImage(int id, int size) {
        BufferedImage bi = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = bi.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color[] colors = {
                new Color(230, 75, 75),
                new Color(65, 165, 95),
                new Color(65, 130, 225),
                new Color(240, 165, 45),
                new Color(165, 85, 210),
                new Color(45, 185, 185),
                new Color(225, 95, 155),
                new Color(110, 125, 145)
        };
        Color c = colors[id % colors.length];
        g2.setColor(c);
        g2.fillRoundRect(12, 12, size - 24, size - 24, 22, 22);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 34));
        String label = String.valueOf(id + 1);
        FontMetrics fm = g2.getFontMetrics();
        int x = (size - fm.stringWidth(label)) / 2;
        int y = ((size - fm.getHeight()) / 2) + fm.getAscent();
        g2.drawString(label, x, y);

        g2.dispose();
        return bi;
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));

        // Верхняя панель статистики и кнопка "Новая игра"
        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 4));
        Font topFont = new Font("SansSerif", Font.BOLD, 14);
        movesLabel.setFont(topFont);
        pairsLabel.setFont(topFont);
        timeLabel.setFont(topFont);

        statsPanel.add(movesLabel);
        statsPanel.add(pairsLabel);
        statsPanel.add(timeLabel);

        JButton newGameButton = new JButton("Новая игра");
        newGameButton.setFocusPainted(false);
        newGameButton.addActionListener(e -> resetGame());

        topPanel.add(statsPanel, BorderLayout.WEST);
        topPanel.add(newGameButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Игровое поле 4x4
        JPanel boardPanel = new JPanel(new GridLayout(MemoryGameModel.GRID_SIZE, MemoryGameModel.GRID_SIZE, 8, 8));
        for (int i = 0; i < cardButtons.length; i++) {
            final int index = i;
            JButton btn = new JButton();
            btn.setFocusPainted(false);
            btn.setBackground(CARD_BACK_COLOR);
            btn.setBorder(BorderFactory.createLineBorder(new Color(30, 75, 140), 2));
            btn.addActionListener(e -> handleCardClick(index));
            cardButtons[i] = btn;
            boardPanel.add(btn);
        }
        add(boardPanel, BorderLayout.CENTER);

        // Нижняя строка состояния
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        add(statusLabel, BorderLayout.SOUTH);
    }

    private void startTimers() {
        flipBackTimer = new Timer(1000, e -> {
            model.hideMismatchedCards();
            statusLabel.setText("Выберите карточку.");
            updateView();
        });
        flipBackTimer.setRepeats(false);

        gameClockTimer = new Timer(1000, e -> {
            model.updateElapsedTime();
            updateTimeLabel();
        });
        gameClockTimer.start();
    }

    private void handleCardClick(int index) {
        int result = model.selectCard(index);
        if (result == 0) {
            return;
        }

        updateView();

        if (result == 1) {
            statusLabel.setText("Открыта первая карточка. Выберите вторую.");
        } else if (result == 2) {
            if (model.isGameWon()) {
                gameClockTimer.stop();
                model.updateElapsedTime();
                updateTimeLabel();
                String winText = "Победа! Все пары найдены за " + model.getMoves()
                        + " ходов (время: " + formatTime(model.getElapsedSeconds()) + ").";
                statusLabel.setText(winText);
                JOptionPane.showMessageDialog(
                        this,
                        "Поздравляем! Вы нашли все пары за " + model.getMoves()
                                + " ходов.Затраченное время: " + formatTime(model.getElapsedSeconds()),
                        "Победа",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                statusLabel.setText("Пара найдена! Выберите следующую карточку.");
            }
        } else if (result == 3) {
            statusLabel.setText("Не совпало! Карточки закроются через 1 секунду...");
            flipBackTimer.start();
        }
    }

    private void updateView() {
        movesLabel.setText("Ходов: " + model.getMoves());
        pairsLabel.setText("Пары: " + model.getMatchedPairs() + "/" + MemoryGameModel.TOTAL_PAIRS);

        for (int i = 0; i < cardButtons.length; i++) {
            Card card = model.getCard(i);
            JButton btn = cardButtons[i];

            if (card.isMatched()) {
                btn.setBackground(CARD_MATCHED_COLOR);
                btn.setIcon(iconCache.get(card.getImageName()));
            } else if (card.isFaceUp()) {
                btn.setBackground(CARD_OPEN_COLOR);
                btn.setIcon(iconCache.get(card.getImageName()));
            } else {
                btn.setBackground(CARD_BACK_COLOR);
                btn.setIcon(null);
            }
        }
    }

    private void updateTimeLabel() {
        timeLabel.setText("Время: " + formatTime(model.getElapsedSeconds()));
    }

    private String formatTime(int totalSeconds) {
        int mins = totalSeconds / 60;
        int secs = totalSeconds % 60;
        return String.format("%02d:%02d", mins, secs);
    }

    private void resetGame() {
        if (flipBackTimer != null && flipBackTimer.isRunning()) {
            flipBackTimer.stop();
        }
        model.resetGame();
        statusLabel.setText("Выберите карточку.");
        updateTimeLabel();
        updateView();
        if (gameClockTimer != null && !gameClockTimer.isRunning()) {
            gameClockTimer.start();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
