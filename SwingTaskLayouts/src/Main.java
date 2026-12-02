import javax.swing.*; // Импортируем компоненты библиотеки Swing
import java.awt.*; // Импортируем менеджеры расположения из AWT
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    void task1() {
        JFrame frame = new JFrame("Марар Шныревич");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JFrame secFrame = new JFrame();
        secFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        secFrame.setLayout(new FlowLayout());

        JLabel label = new JLabel("Введите имя");
        frame.add(label);

        JTextField text = new JTextField();
        frame.add(text);

        JButton btn = new JButton("Сохранить", new ImageIcon("icon.png"));
        frame.add(btn);

        JLabel text1 = new JLabel("Привет, " + text.getText());
        secFrame.add(text1);


        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(text.getText().isEmpty()) {
                    System.out.println("Введите текст пожалуйста");
                }
                else {
                    secFrame.setVisible(true);
                }
            }
        });

        frame.setBounds(900, 500, 400, 300);
        secFrame.setBounds(1400, 900, 400, 300);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Марар Шныревич");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JFrame secFrame = new JFrame();
        secFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        secFrame.setLayout(new FlowLayout());

        JLabel label = new JLabel("Введите имя");
        frame.add(label);

        JTextField text = new JTextField(20);
        frame.add(text);

        JButton btn = new JButton("Сохранить", new ImageIcon("icon.jpg"));
        btn.setPreferredSize(new Dimension(150, 40));
        frame.add(btn);



        JLabel text1 = new JLabel("Привет, ");
        secFrame.add(text1);


        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String a = text.getText().trim();
                if(text.getText().trim().isEmpty()) {
                    System.out.println("Введите текст пожалуйста");

                }
                else {
                    text1.setText("Привет, " + a);
                    System.out.println(a);
                    secFrame.setVisible(true);
                }
            }
        });

        frame.setBounds(900, 500, 400, 300);
        secFrame.setBounds(1000, 600, 400, 300);
        frame.setVisible(true);
    }

    }