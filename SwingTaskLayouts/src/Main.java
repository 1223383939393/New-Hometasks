import javax.swing.*;
import java.awt.*;

public class Main {

    static final String SURNAME = "Марар Шныревич";
    static final String ICON_PATH = "icon.png";

    public static void main(String[] args) {
       
        task1();
        // task2();
        // task3();
        // task4();
        // task5();
        // task6();
        // task7();
        // task8();
        // task9();
        // task10();
    }

    
    public static void task1() {
        JFrame frame = new JFrame(SURNAME);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 220);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 20));
        frame.setLocationRelativeTo(null);

        JFrame secFrame = new JFrame("Приветствие");
        secFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        secFrame.setSize(300, 150);
        secFrame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 40));

        JLabel label = new JLabel("Введите имя:");
        label.setPreferredSize(new Dimension(100, 30));

        JTextField text = new JTextField();
        text.setPreferredSize(new Dimension(200, 30));

        JButton btn = new JButton("Сохранить", new ImageIcon(ICON_PATH));
        btn.setPreferredSize(new Dimension(160, 40));

        JLabel greetingLabel = new JLabel("", SwingConstants.CENTER);
        greetingLabel.setPreferredSize(new Dimension(250, 40));
        secFrame.add(greetingLabel);

        btn.addActionListener(e -> {
            String name = text.getText().trim();
            if (name.isEmpty()) {
                System.out.println("Введите текст пожалуйста");
            } else {
                greetingLabel.setText("Привет, " + name + "!");
                secFrame.setLocation(frame.getX() + frame.getWidth() + 10, frame.getY());
                secFrame.setVisible(true);
            }
        });

        frame.add(label);
        frame.add(text);
        frame.add(btn);
        frame.setVisible(true);
    }

   
    public static void task2() {
        JFrame frame = new JFrame(SURNAME);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);
        frame.setLayout(new BorderLayout(10, 10));
        frame.setLocationRelativeTo(null);

        JFrame secFrame = new JFrame("Приветствие");
        secFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        secFrame.setSize(300, 200);
        secFrame.setLayout(new BorderLayout());

        JLabel label = new JLabel("Введите имя:", SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(400, 40));

        JTextField text = new JTextField();
        text.setPreferredSize(new Dimension(200, 40));

        JButton btn = new JButton("Сохранить", new ImageIcon(ICON_PATH));
        btn.setPreferredSize(new Dimension(150, 50));

        JLabel greetingLabel = new JLabel("", SwingConstants.CENTER);
        greetingLabel.setPreferredSize(new Dimension(250, 50));
        secFrame.add(greetingLabel, BorderLayout.CENTER);

        btn.addActionListener(e -> {
            String name = text.getText().trim();
            if (!name.isEmpty()) {
                greetingLabel.setText("Привет, " + name + "!");
                secFrame.setLocation(frame.getX() + frame.getWidth() + 10, frame.getY());
                secFrame.setVisible(true);
            }
        });

        frame.add(label, BorderLayout.NORTH);
        frame.add(text, BorderLayout.CENTER);
        frame.add(btn, BorderLayout.SOUTH);
        frame.setVisible(true);
    }


    public static void task3() {
        JFrame frame = new JFrame(SURNAME);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 250);
        frame.setLayout(new GridLayout(3, 1, 5, 5));
        frame.setLocationRelativeTo(null);

        JFrame secFrame = new JFrame("Приветствие");
        secFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        secFrame.setSize(300, 150);
        secFrame.setLayout(new GridLayout(1, 1));

        JLabel label = new JLabel("Введите имя:", SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(300, 50));

        JTextField text = new JTextField();
        text.setPreferredSize(new Dimension(300, 50));

        JButton btn = new JButton("Сохранить", new ImageIcon(ICON_PATH));
        btn.setPreferredSize(new Dimension(300, 50));

        JLabel greetingLabel = new JLabel("", SwingConstants.CENTER);
        greetingLabel.setPreferredSize(new Dimension(280, 100));
        secFrame.add(greetingLabel);

        btn.addActionListener(e -> {
            String name = text.getText().trim();
            if (!name.isEmpty()) {
                greetingLabel.setText("Привет, " + name + "!");
                secFrame.setLocation(frame.getX() + frame.getWidth() + 10, frame.getY());
                secFrame.setVisible(true);
            }
        });

        frame.add(label);
        frame.add(text);
        frame.add(btn);
        frame.setVisible(true);
    }


    public static void task4() {
        JFrame frame = new JFrame(SURNAME);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 250);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        frame.setLocationRelativeTo(null);

        JFrame secFrame = new JFrame("Приветствие");
        secFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        secFrame.setSize(300, 150);
        secFrame.setLayout(new BoxLayout(secFrame.getContentPane(), BoxLayout.Y_AXIS));

        JLabel label = new JLabel("Введите имя:");
        label.setMaximumSize(new Dimension(200, 30));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField text = new JTextField();
        text.setMaximumSize(new Dimension(250, 35));
        text.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btn = new JButton("Сохранить", new ImageIcon(ICON_PATH));
        btn.setMaximumSize(new Dimension(180, 45));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel greetingLabel = new JLabel("");
        greetingLabel.setMaximumSize(new Dimension(250, 50));
        greetingLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        secFrame.add(Box.createVerticalGlue());
        secFrame.add(greetingLabel);
        secFrame.add(Box.createVerticalGlue());

        btn.addActionListener(e -> {
            String name = text.getText().trim();
            if (!name.isEmpty()) {
                greetingLabel.setText("Привет, " + name + "!");
                secFrame.setLocation(frame.getX() + frame.getWidth() + 10, frame.getY());
                secFrame.setVisible(true);
            }
        });

        frame.add(Box.createVerticalStrut(20));
        frame.add(label);
        frame.add(Box.createVerticalStrut(10));
        frame.add(text);
        frame.add(Box.createVerticalStrut(15));
        frame.add(btn);
        frame.setVisible(true);
    }

  
    public static void task5() {
        JFrame frame = new JFrame(SURNAME);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);
        frame.setLayout(new GridBagLayout());
        frame.setLocationRelativeTo(null);

        JFrame secFrame = new JFrame("Приветствие");
        secFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        secFrame.setSize(300, 150);
        secFrame.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.gridx = 0;

        JLabel label = new JLabel("Введите имя:");
        label.setPreferredSize(new Dimension(150, 25));
        gbc.gridy = 0;
        frame.add(label, gbc);

        JTextField text = new JTextField();
        text.setPreferredSize(new Dimension(220, 30));
        gbc.gridy = 1;
        frame.add(text, gbc);

        JButton btn = new JButton("Сохранить", new ImageIcon(ICON_PATH));
        btn.setPreferredSize(new Dimension(160, 40));
        gbc.gridy = 2;
        frame.add(btn, gbc);

        JLabel greetingLabel = new JLabel("");
        greetingLabel.setPreferredSize(new Dimension(200, 40));
        secFrame.add(greetingLabel);

        btn.addActionListener(e -> {
            String name = text.getText().trim();
            if (!name.isEmpty()) {
                greetingLabel.setText("Привет, " + name + "!");
                secFrame.setLocation(frame.getX() + frame.getWidth() + 10, frame.getY());
                secFrame.setVisible(true);
            }
        });

        frame.setVisible(true);
    }

    
    public static void task6() {
        final int[] count = {0};

        JFrame frame = new JFrame(SURNAME);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        frame.setLocationRelativeTo(null);

        JLabel scoreLabel = new JLabel("0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 28));
        scoreLabel.setPreferredSize(new Dimension(400, 60));
        frame.add(scoreLabel);

        int[] increments = {1, 2, 5, 10};
        for (int i = 0; i < 4; i++) {
            int step = increments[i];
            JButton btn = new JButton((i + 1) + " (+" + step + ")");
            btn.setPreferredSize(new Dimension(200, 120));
            btn.addActionListener(e -> {
                count[0] += step;
                scoreLabel.setText(String.valueOf(count[0]));
            });
            frame.add(btn);
        }

        frame.setVisible(true);
    }

    public static void task7() {
        final int[] count = {0};

        JFrame frame = new JFrame(SURNAME);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(new GridLayout(3, 1, 10, 10));
        frame.setLocationRelativeTo(null);

        JLabel scoreLabel = new JLabel("0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 28));
        frame.add(scoreLabel);

        JPanel row1 = new JPanel(new GridLayout(1, 2, 10, 10));
        JPanel row2 = new JPanel(new GridLayout(1, 2, 10, 10));

        int[] increments = {1, 2, 5, 10};
        for (int i = 0; i < 4; i++) {
            int step = increments[i];
            JButton btn = new JButton((i + 1) + " (+" + step + ")");
            btn.addActionListener(e -> {
                count[0] += step;
                scoreLabel.setText(String.valueOf(count[0]));
            });
            if (i < 2) {
                row1.add(btn);
            } else {
                row2.add(btn);
            }
        }

        frame.add(row1);
        frame.add(row2);
        frame.setVisible(true);
    }


    public static void task8() {
        final int[] count = {0};

        JFrame frame = new JFrame(SURNAME);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        frame.setLocationRelativeTo(null);

        JLabel scoreLabel = new JLabel("0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 28));
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        scoreLabel.setMaximumSize(new Dimension(400, 80));

        JPanel row1 = new JPanel();
        row1.setLayout(new BoxLayout(row1, BoxLayout.X_AXIS));
        JPanel row2 = new JPanel();
        row2.setLayout(new BoxLayout(row2, BoxLayout.X_AXIS));

        int[] increments = {1, 2, 5, 10};
        for (int i = 0; i < 4; i++) {
            int step = increments[i];
            JButton btn = new JButton((i + 1) + " (+" + step + ")");
            btn.setMaximumSize(new Dimension(200, 120));
            btn.addActionListener(e -> {
                count[0] += step;
                scoreLabel.setText(String.valueOf(count[0]));
            });
            if (i < 2) {
                row1.add(btn);
                if (i == 0) row1.add(Box.createHorizontalStrut(20));
            } else {
                row2.add(btn);
                if (i == 2) row2.add(Box.createHorizontalStrut(20));
            }
        }

        frame.add(Box.createVerticalStrut(30));
        frame.add(scoreLabel);
        frame.add(Box.createVerticalStrut(30));
        frame.add(row1);
        frame.add(Box.createVerticalStrut(20));
        frame.add(row2);
        frame.setVisible(true);
    }

    public static void task9() {
        final int[] count = {0};

        JFrame frame = new JFrame(SURNAME);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(new GridBagLayout());
        frame.setLocationRelativeTo(null);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;

        JLabel scoreLabel = new JLabel("0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 28));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        frame.add(scoreLabel, gbc);

        JButton btn1 = new JButton("1 (+1)");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 0.66;
        frame.add(btn1, gbc);

        JButton btn2 = new JButton("2 (+2)");
        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 0.33;
        frame.add(btn2, gbc);

        JButton btn3 = new JButton("3 (+5)");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0.33;
        frame.add(btn3, gbc);

        JButton btn4 = new JButton("4 (+10)");
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 0.66;
        frame.add(btn4, gbc);

        btn1.addActionListener(e -> scoreLabel.setText(String.valueOf(count[0] += 1)));
        btn2.addActionListener(e -> scoreLabel.setText(String.valueOf(count[0] += 2)));
        btn3.addActionListener(e -> scoreLabel.setText(String.valueOf(count[0] += 5)));
        btn4.addActionListener(e -> scoreLabel.setText(String.valueOf(count[0] += 10)));

        frame.setVisible(true);
    }

    public static void task10() {
        final int[] count = {0};

        JFrame frame = new JFrame(SURNAME);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(new BorderLayout(15, 15));
        frame.setLocationRelativeTo(null);

        JLabel scoreLabel = new JLabel("0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 32));

        JButton btn1 = new JButton("1 (+1)");
        btn1.setPreferredSize(new Dimension(120, 100));

        JButton btn2 = new JButton("2 (+2)");
        btn2.setPreferredSize(new Dimension(100, 100));

        JButton btn3 = new JButton("3 (+5)");
        btn3.setPreferredSize(new Dimension(120, 100));

        JButton btn4 = new JButton("4 (+10)");
        btn4.setPreferredSize(new Dimension(100, 100));

        btn1.addActionListener(e -> scoreLabel.setText(String.valueOf(count[0] += 1)));
        btn2.addActionListener(e -> scoreLabel.setText(String.valueOf(count[0] += 2)));
        btn3.addActionListener(e -> scoreLabel.setText(String.valueOf(count[0] += 5)));
        btn4.addActionListener(e -> scoreLabel.setText(String.valueOf(count[0] += 10)));

        frame.add(btn2, BorderLayout.NORTH);
        frame.add(btn1, BorderLayout.WEST);
        frame.add(scoreLabel, BorderLayout.CENTER);
        frame.add(btn3, BorderLayout.EAST);
        frame.add(btn4, BorderLayout.SOUTH);

        frame.setVisible(true);
    }


}
