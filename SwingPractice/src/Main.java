import javax.swing.*; // Импортируем компоненты библиотеки Swing
import java.awt.*; // Импортируем менеджеры расположения из AWT


void checkBox() {
    JFrame frame = new JFrame("Сафаров Марат - галочка");
    frame.setSize(400, 200);
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    JCheckBox check = new JCheckBox("Включить режим", false);
    check.setPreferredSize(new Dimension(200, 100));
    check.addItemListener(e -> {
        boolean isChecked = check.isSelected();
        System.out.println("Режим включен: " + isChecked);
    });
    frame.add(check);

    frame.setLayout(new FlowLayout());
    frame.setVisible(true);
}

void radioButton() {
    JFrame frame = new JFrame("Сафаров Марат - переключатель");
    frame.setSize(400, 200);
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    JRadioButton rb1 = new JRadioButton("Вариант 1", true);
    frame.add(rb1);
    JRadioButton rb2 = new JRadioButton("Вариант 2", false);
    frame.add(rb2);
    JRadioButton rb3 = new JRadioButton("Вариант 3", false);
    frame.add(rb3);

    ButtonGroup group = new ButtonGroup();
    group.add(rb1);
    group.add(rb2);
    group.add(rb3);


    rb1.addActionListener(e -> {
        System.out.println("Выбран Вариант 1");
    });
    rb2.addActionListener(e -> {
        System.out.println("Выбран Вариант 2");
    });
    rb3.addActionListener(e -> {
        System.out.println("Выбран Вариант 3");
    });


    frame.setLayout(new FlowLayout());
    frame.setVisible(true);
}

void comboBox() {
    JFrame frame = new JFrame("Сафаров Марат - переключатель");
    frame.setSize(400, 200);
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    String[] items = {"Пункт A", "Пункт B", "Пункт C"};
    JComboBox<String> comboBox = new JComboBox<>(items);

    comboBox.addActionListener(e -> {
        String selected = (String) comboBox.getSelectedItem();
        System.out.println("Выбрано: " + selected);
    });
    frame.add(comboBox);


    frame.setLayout(new FlowLayout());
    frame.setVisible(true);
}

void list() {
    JFrame frame = new JFrame("Сафаров Марат - список");
    frame.setSize(400, 200);
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    String[] data = {"Строка 1", "Строка 2", "Строка 3", "Строка 4", "Строка 5"};
    JList<String> list = new JList<>(data);
    list.setVisibleRowCount(5);
    JScrollPane scrollPane = new JScrollPane(list);

    list.addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) {
            System.out.println("Выбраны: " + list.getSelectedValuesList());
        }
    });
    frame.add(scrollPane);

    frame.setLayout(new FlowLayout());
    frame.setVisible(true);
}

void slider() {
    JFrame frame = new JFrame("Сафаров Марат - слайдер");
    frame.setSize(400, 200);
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    JSlider slider = new JSlider(JSlider.HORIZONTAL, 0, 100, 0);
    slider.setMajorTickSpacing(25);
    slider.setMinorTickSpacing(5);
    slider.setPaintTicks(true);
    slider.setPaintLabels(true);

    slider.addChangeListener(e -> {
        System.out.println("Значение: " + slider.getValue());
    });
    frame.add(slider);

    frame.setLayout(new FlowLayout());
    frame.setVisible(true);
}

void spinner() {
    JFrame frame = new JFrame("Сафаров Марат - спиннер");
    frame.setSize(400, 200);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    SpinnerNumberModel model = new SpinnerNumberModel(5, 0, 100, 1);
    JSpinner spinner = new JSpinner(model);

    spinner.addChangeListener(e -> {
        int value = (int) spinner.getValue();
        System.out.println("Новое значение счётчика: " + value);
    });
    frame.add(spinner);

    frame.setLayout(new FlowLayout());
    frame.setVisible(true);
}

void doubleSlider() {
    JFrame frame = new JFrame("Сафаров Марат - двойной слайдер");
    frame.setSize(400, 200);
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    JSlider minSlider = new JSlider(0, 100, 20);
    minSlider.setMajorTickSpacing(25);
    minSlider.setMinorTickSpacing(5);
    minSlider.setPaintTicks(true);
    minSlider.setPaintLabels(true);
    JSlider maxSlider = new JSlider(0, 100, 80);
    maxSlider.setMajorTickSpacing(25);
    maxSlider.setMinorTickSpacing(5);
    maxSlider.setPaintTicks(true);
    maxSlider.setPaintLabels(true);

    minSlider.addChangeListener(e -> {
        if (minSlider.getValue() > maxSlider.getValue()) {
            minSlider.setValue(maxSlider.getValue());
        }
        System.out.println("Минимальное Значение: " + minSlider.getValue());
    });

    maxSlider.addChangeListener(e -> {
        if (maxSlider.getValue() < minSlider.getValue()) {
            maxSlider.setValue(minSlider.getValue());
        }
        System.out.println("Максимальное Значение: " + maxSlider.getValue());
    });
    frame.add(minSlider);
    frame.add(maxSlider);

    frame.setLayout(new FlowLayout());
    frame.setVisible(true);
}

void chooseSome() {
    JFrame frame = new JFrame("Сафаров Марат - выбор из нескольких");
    frame.setSize(400, 200);
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    JPanel panel = new JPanel(new GridLayout(2, 2));
    JCheckBox cb1 = new JCheckBox("Вариант 1");
    cb1.addItemListener(e -> {
        boolean isChecked = cb1.isSelected();
        System.out.println("Вариант 1 включен: " + isChecked);
    });
    JCheckBox cb2 = new JCheckBox("Вариант 1");
    cb2.addItemListener(e -> {
        boolean isChecked = cb2.isSelected();
        System.out.println("Вариант 2 включен: " + isChecked);
    });
    JCheckBox cb3 = new JCheckBox("Вариант 3");
    cb3.addItemListener(e -> {
        boolean isChecked = cb3.isSelected();
        System.out.println("Вариант 3 включен: " + isChecked);
    });
    JCheckBox cb4 = new JCheckBox("Вариант 4");
    cb4.addItemListener(e -> {
        boolean isChecked = cb4.isSelected();
        System.out.println("Вариант 4 включен: " + isChecked);
    });

    panel.add(cb1); panel.add(cb2);
    panel.add(cb3); panel.add(cb4);

    frame.add(panel);

//    frame.setLayout(new FlowLayout());
    frame.setVisible(true);
}

void main() {
    JFrame frame = new JFrame("Сафаров Марат");
    frame.setSize(800, 600);
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    JButton btn1 = new JButton("Галочка");
    btn1.setPreferredSize(new Dimension(450, 50));
    btn1.addActionListener(e -> {
        checkBox();
    });
    frame.add(btn1);

    JButton btn2 = new JButton("Переключатель");
    btn2.setPreferredSize(new Dimension(450, 50));
    btn2.addActionListener(e -> {
        radioButton();
    });
    frame.add(btn2);

    JButton btn3 = new JButton("Выпадающий список");
    btn3.setPreferredSize(new Dimension(450, 50));
    btn3.addActionListener(e -> {
        comboBox();
    });
    frame.add(btn3);

    JButton btn4 = new JButton("Список");
    btn4.setPreferredSize(new Dimension(450, 50));
    btn4.addActionListener(e -> {
        list();
    });
    frame.add(btn4);

    JButton btn5 = new JButton("Ползунок");
    btn5.setPreferredSize(new Dimension(450, 50));
    btn5.addActionListener(e -> {
        slider();
    });
    frame.add(btn5);

    JButton btn6 = new JButton("Счетчик");
    btn6.setPreferredSize(new Dimension(450, 50));
    btn6.addActionListener(e -> {
        spinner();
    });
    frame.add(btn6);

    JButton btn7 = new JButton("Двойной ползунок");
    btn7.setPreferredSize(new Dimension(450, 50));
    btn7.addActionListener(e -> {
        doubleSlider();
    });
    frame.add(btn7);

    JButton btn8 = new JButton("Множественный выбор из группы");
    btn8.setPreferredSize(new Dimension(450, 50));
    btn8.addActionListener(e -> {
        chooseSome();
    });
    frame.add(btn8);


    frame.setLayout(new FlowLayout());
    frame.setVisible(true);
}