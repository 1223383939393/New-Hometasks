import javax.swing.*;
import java.awt.*;


void inputText(JTextField in) {

}

void main() {
    JFrame frame = new JFrame("Подсчет разницы времени");
    frame.setSize(320, 900); // Задаём размеры окна в пикселях
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    JPanel panel2 = new JPanel();
    panel2.setLayout(new BoxLayout(panel2, BoxLayout.X_AXIS));
    //frame.setLayout(new FlowLayout());
    frame.add(panel);
    panel.add(panel2);
    JLabel choose = new JLabel("Режим: ");
    panel2.add(choose);

    String[] items = {
            "Только дата(дд.мм.гггг)",
            "Дата + Время(дд.мм.гггг чч:мм)",
            "Только время (чч:мм)"
    };
    JComboBox<String> mode =  new JComboBox<>(items);
    panel2.add(mode);

    JLabel fromDate = new JLabel("От (дата): ");
    panel.add(fromDate);

    JTextField inpFrom = new JTextField(20);

    panel.add(inpFrom);

    JLabel toDate = new JLabel("До (дата): ");
    panel.add(toDate);

    JTextField inpTo = new JTextField(20);
    panel.add(inpTo);

    JButton count = new JButton("Рассчитать разницу");
    count.setPreferredSize(new Dimension(400, 20));
    panel.add(count);

    JLabel example = new JLabel("");
    if(mode.getSelectedIndex() == 0) {
        example.setText("Пример: 01.01.2025");
    } else if (mode.getSelectedIndex() == 1) {
        example.setText("Пример: 01.01.2025 11:11");
    }
    else {
        example.setText("11:11");
    }
    example.setFont(new Font("Arial", Font.ITALIC, 12));
    panel.add(example);

    JTextArea output = new JTextArea(20, 20);
    output.setEditable(false);
    panel.add(output);


    count.addActionListener(e -> {
        String s = inpFrom.getText();
        String[] arr = s.split(".");
        if(mode.getSelectedIndex() == 0) {
            if(Integer.parseInt(arr[0]) > 31 || Integer.parseInt(arr[1]) > 12) {
                output.setText("Неправильно введен день/месяц");
            }
        } else if (mode.getSelectedIndex() == 1) {

        }
        else {

        }
    });
    frame.setVisible(true);
}
