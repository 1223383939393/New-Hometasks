import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    private final TicTacToeModel model;
    private final JButton[][] buttons;
    private final JLabel statusLabel;

    public Main() {
        super("Сафаров — Крестики-нолики");
        this.model = new TicTacToeModel();
        this.buttons = new JButton[3][3];
        this.statusLabel = new JLabel("Ход: X", SwingConstants.CENTER);

        initUI();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(360, 440);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        add(statusLabel, BorderLayout.NORTH);

        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 6, 6));
        Font cellFont = new Font("SansSerif", Font.BOLD, 42);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                final int row = r;
                final int col = c;
                JButton btn = new JButton("");
                btn.setFont(cellFont);
                btn.setFocusPainted(false);
                btn.setBackground(Color.WHITE);
                btn.addActionListener(e -> handleCellClick(row, col));
                buttons[r][c] = btn;
                boardPanel.add(btn);
            }
        }
        add(boardPanel, BorderLayout.CENTER);

        JButton newGameBtn = new JButton("Новая игра");
        newGameBtn.setFont(new Font("SansSerif", Font.PLAIN, 16));
        newGameBtn.addActionListener(e -> resetGame());
        add(newGameBtn, BorderLayout.SOUTH);
    }

    private void handleCellClick(int row, int col) {
        try {
            model.makeMove(row, col);
            updateView();

            if (model.isGameOver()) {
                highlightWinningLine();
                String endMessage = (model.getWinner() != null)
                        ? "Победил игрок " + model.getWinner() + "!"
                        : "Ничья!";
                statusLabel.setText(endMessage);
                JOptionPane.showMessageDialog(this, endMessage, "Игра окончена", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IllegalMoveException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Недопустимый ход", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void updateView() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Cell cell = model.getCell(r, c);
                buttons[r][c].setText(cell.toString());
                if (cell == Cell.X) {
                    buttons[r][c].setForeground(new Color(30, 100, 200));
                } else if (cell == Cell.O) {
                    buttons[r][c].setForeground(new Color(200, 50, 50));
                }
            }
        }
        if (!model.isGameOver()) {
            statusLabel.setText("Ход: " + model.getCurrentPlayer());
        }
    }

    private void highlightWinningLine() {
        int[][] line = model.getWinningLine();
        if (line != null) {
            for (int[] coords : line) {
                buttons[coords[0]][coords[1]].setBackground(new Color(170, 240, 170));
            }
        }
    }

    private void resetGame() {
        model.reset();
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                buttons[r][c].setText("");
                buttons[r][c].setBackground(Color.WHITE);
            }
        }
        statusLabel.setText("Ход: X");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
