import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Main extends JFrame {
    private final SeaBattleModel model;
    private final JButton[][] playerButtons;
    private final JButton[][] botButtons;

    private final JLabel statusLabel;
    private final JButton rotateButton;
    private final JButton randomButton;
    private final JButton newGameButton;

    private Timer botTimer;

    public Main() {
        super("Сафаров — Морской бой (12×12)");
        model = new SeaBattleModel();
        playerButtons = new JButton[Board.SIZE][Board.SIZE];
        botButtons = new JButton[Board.SIZE][Board.SIZE];

        statusLabel = new JLabel("", SwingConstants.CENTER);
        rotateButton = new JButton("Повернуть корабль (Горизонтально)");
        randomButton = new JButton("Расставить случайно");
        newGameButton = new JButton("Новая игра");

        initUI();
        updateView();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(960, 560);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Верхняя панель статуса
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(statusLabel, BorderLayout.NORTH);

        // Центральная панель с двумя полями 12x12
        JPanel boardsContainer = new JPanel(new GridLayout(1, 2, 20, 0));
        boardsContainer.add(createBoardPanel("Ваше поле (12×12)", playerButtons, true));
        boardsContainer.add(createBoardPanel("Поле противника / Бот (12×12)", botButtons, false));
        add(boardsContainer, BorderLayout.CENTER);

        // Нижняя панель управления
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        rotateButton.addActionListener(e -> {
            model.toggleOrientation();
            rotateButton.setText(model.isHorizontalPlacement()
                    ? "Повернуть корабль (Горизонтально)"
                    : "Повернуть корабль (Вертикально)");
        });

        randomButton.addActionListener(e -> {
            if (botTimer != null) botTimer.stop();
            model.autoPlacePlayerFleet();
            updateView();
        });

        newGameButton.addActionListener(e -> {
            if (botTimer != null) botTimer.stop();
            model.resetGame();
            rotateButton.setText("Повернуть корабль (Горизонтально)");
            updateView();
        });

        controlPanel.add(rotateButton);
        controlPanel.add(randomButton);
        controlPanel.add(newGameButton);
        add(controlPanel, BorderLayout.SOUTH);

        // Таймер для плавной пошаговой стрельбы бота
        botTimer = new Timer(450, e -> {
            int res = model.botStep();
            updateView();
            if (model.isGameOver()) {
                botTimer.stop();
                JOptionPane.showMessageDialog(this, model.getWinnerText(), "Игра окончена", JOptionPane.INFORMATION_MESSAGE);
            } else if (model.isPlayerTurn() || res == -1) {
                botTimer.stop();
            }
        });
    }

    private JPanel createBoardPanel(String title, JButton[][] buttons, boolean isPlayerField) {
        JPanel wrapper = new JPanel(new BorderLayout(5, 5));
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        wrapper.add(titleLabel, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(Board.SIZE, Board.SIZE, 1, 1));
        grid.setBackground(Color.GRAY);
        Font cellFont = new Font("SansSerif", Font.BOLD, 14);

        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                final int row = r;
                final int col = c;
                JButton btn = new JButton("");
                btn.setFont(cellFont);
                btn.setMargin(new Insets(0, 0, 0, 0));
                btn.setFocusPainted(false);
                btn.setBackground(new Color(235, 245, 255));

                if (isPlayerField) {
                    btn.addActionListener(e -> handlePlayerFieldClick(row, col));
                    btn.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseEntered(MouseEvent e) {
                            previewShipPlacement(row, col);
                        }

                        @Override
                        public void mouseExited(MouseEvent e) {
                            if (model.isSetupPhase()) {
                                updateView();
                            }
                        }
                    });
                } else {
                    btn.addActionListener(e -> handleBotFieldClick(row, col));
                }

                buttons[r][c] = btn;
                grid.add(btn);
            }
        }
        wrapper.add(grid, BorderLayout.CENTER);
        return wrapper;
    }

    private void previewShipPlacement(int r, int c) {
        if (!model.isSetupPhase()) return;
        updateView();
        int len = model.getCurrentShipLength();
        boolean horiz = model.isHorizontalPlacement();
        boolean valid = model.getPlayerBoard().canPlaceShip(r, c, len, horiz);

        Color previewColor = valid ? new Color(140, 220, 140) : new Color(255, 160, 160);
        for (int i = 0; i < len; i++) {
            int nr = horiz ? r : r + i;
            int nc = horiz ? c + i : c;
            if (nr >= 0 && nr < Board.SIZE && nc >= 0 && nc < Board.SIZE) {
                playerButtons[nr][nc].setBackground(previewColor);
            }
        }
    }

    private void handlePlayerFieldClick(int r, int c) {
        if (!model.isSetupPhase()) return;
        if (model.placeNextPlayerShip(r, c)) {
            updateView();
        }
    }

    private void handleBotFieldClick(int r, int c) {
        if (model.isSetupPhase() || model.isGameOver() || !model.isPlayerTurn()) {
            return;
        }
        int res = model.playerShoot(r, c);
        if (res == -1) return;

        updateView();

        if (model.isGameOver()) {
            JOptionPane.showMessageDialog(this, model.getWinnerText(), "Игра окончена", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        if (!model.isPlayerTurn()) {
            botTimer.start();
        }
    }

    private void updateView() {
        // Обновление статуса и кнопок управления
        rotateButton.setEnabled(model.isSetupPhase());
        randomButton.setEnabled(model.isSetupPhase());

        if (model.isSetupPhase()) {
            statusLabel.setText("Расстановка флота: поставьте корабль на "
                    + model.getCurrentShipLength() + " кл. (осталось: "
                    + model.getRemainingShipsToPlace() + ") или нажмите «Расставить случайно»");
        } else if (model.isGameOver()) {
            statusLabel.setText(model.getWinnerText());
        } else if (model.isPlayerTurn()) {
            statusLabel.setText("Ваш ход! Стреляйте по полю противника.");
        } else {
            statusLabel.setText("Ход бота...");
        }

        // Отрисовка поля игрока
        Board pBoard = model.getPlayerBoard();
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                CellState st = pBoard.getCell(r, c);
                JButton btn = playerButtons[r][c];
                applyCellStyle(btn, st, true);
            }
        }

        // Отрисовка поля бота
        Board bBoard = model.getBotBoard();
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                CellState st = bBoard.getCell(r, c);
                JButton btn = botButtons[r][c];
                applyCellStyle(btn, st, false);
            }
        }
    }

    private void applyCellStyle(JButton btn, CellState st, boolean showShips) {
        switch (st) {
            case EMPTY:
                btn.setText("");
                btn.setBackground(new Color(235, 245, 255));
                break;
            case SHIP:
                if (showShips) {
                    btn.setText("");
                    btn.setBackground(new Color(70, 130, 180));
                } else {
                    btn.setText("");
                    btn.setBackground(new Color(235, 245, 255));
                }
                break;
            case MISS:
                btn.setText("*");
                btn.setForeground(Color.DARK_GRAY);
                btn.setBackground(new Color(220, 225, 230));
                break;
            case HIT:
                btn.setText("X");
                btn.setForeground(Color.BLACK);
                btn.setBackground(Color.ORANGE);
                break;
            case SUNK:
                btn.setText("X");
                btn.setForeground(Color.WHITE);
                btn.setBackground(Color.RED);
                break;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
