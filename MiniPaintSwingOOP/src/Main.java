import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    private final PaintModel model;
    private final DrawingCanvas canvas;
    private final JLabel brushSizeLabel;

    private static final Color[] PALETTE_COLORS = {
            Color.BLACK,
            Color.DARK_GRAY,
            Color.RED,
            Color.ORANGE,
            Color.YELLOW,
            Color.GREEN,
            Color.CYAN,
            Color.BLUE,
            Color.MAGENTA,
            new Color(139, 69, 19) // Коричневый
    };

    public Main() {
        super("Сафаров — Mini Paint");
        this.model = new PaintModel();
        this.canvas = new DrawingCanvas(model);
        this.brushSizeLabel = new JLabel(String.valueOf(model.getBrushSize()), SwingConstants.CENTER);

        initUI();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 5));

        JPanel topControlPanel = new JPanel();
        topControlPanel.setLayout(new BoxLayout(topControlPanel, BoxLayout.Y_AXIS));
        topControlPanel.setBorder(BorderFactory.createEmptyBorder(8, 10, 5, 10));

        // 1-я строка: размер кисти
        JPanel brushRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        brushRow.add(new JLabel("Кисть:"));

        JButton minusBtn = new JButton("−");
        minusBtn.setFocusPainted(false);
        minusBtn.addActionListener(e -> {
            model.decreaseBrushSize();
            brushSizeLabel.setText(String.valueOf(model.getBrushSize()));
        });

        brushSizeLabel.setPreferredSize(new Dimension(28, 24));
        brushSizeLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

        JButton plusBtn = new JButton("+");
        plusBtn.setFocusPainted(false);
        plusBtn.addActionListener(e -> {
            model.increaseBrushSize();
            brushSizeLabel.setText(String.valueOf(model.getBrushSize()));
        });

        brushRow.add(minusBtn);
        brushRow.add(brushSizeLabel);
        brushRow.add(plusBtn);

        // 2-я строка: палитра из 10 цветов + JColorChooser
        JPanel colorRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 2));
        colorRow.add(new JLabel("Цвет: "));

        for (Color color : PALETTE_COLORS) {
            JButton colorBtn = new JButton();
            colorBtn.setPreferredSize(new Dimension(24, 24));
            colorBtn.setBackground(color);
            colorBtn.setOpaque(true);
            colorBtn.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            colorBtn.setFocusPainted(false);
            colorBtn.addActionListener(e -> model.setCurrentColor(color));
            colorRow.add(colorBtn);
        }

        JButton customColorBtn = new JButton("...");
        customColorBtn.setPreferredSize(new Dimension(32, 24));
        customColorBtn.setToolTipText("Выбрать другой цвет");
        customColorBtn.setFocusPainted(false);
        customColorBtn.addActionListener(e -> {
            Color chosen = JColorChooser.showDialog(this, "Выберите цвет", model.getCurrentColor());
            if (chosen != null) {
                model.setCurrentColor(chosen);
            }
        });
        colorRow.add(customColorBtn);

        // 3-я строка: выбор фигуры
        JPanel toolRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        toolRow.add(new JLabel("Фигура:"));

        JComboBox<ToolType> toolComboBox = new JComboBox<>(ToolType.values());
        toolComboBox.addActionListener(e -> {
            ToolType selected = (ToolType) toolComboBox.getSelectedItem();
            model.setCurrentTool(selected);
        });
        toolRow.add(toolComboBox);

        // 4-я строка: кнопка очистки
        JPanel clearRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        JButton clearBtn = new JButton("Очистить");
        clearBtn.setFocusPainted(false);
        clearBtn.addActionListener(e -> canvas.clearCanvas());
        clearRow.add(clearBtn);

        topControlPanel.add(brushRow);
        topControlPanel.add(colorRow);
        topControlPanel.add(toolRow);
        topControlPanel.add(clearRow);

        add(topControlPanel, BorderLayout.NORTH);

        JPanel canvasWrapper = new JPanel(new BorderLayout());
        canvasWrapper.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 10, 10, 10),
                BorderFactory.createLineBorder(Color.LIGHT_GRAY)
        ));
        canvasWrapper.add(canvas, BorderLayout.CENTER);
        add(canvasWrapper, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
