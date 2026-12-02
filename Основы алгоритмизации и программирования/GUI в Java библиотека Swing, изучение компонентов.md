
## 1. Как в Swing строится работа с компонентом галочка, вкл/выкл (`JCheckBox`)

* **Создание:** Используется класс `JCheckBox`. Передаётся текст подписи и начальное состояние (`true` или `false`): `JCheckBox cb = new JCheckBox("Включить режим", true);`.
* **Настройка внешнего вида:**
  * Текст и шрифт: `setText()`, `setFont()`, `setForeground()`.
  * Своя иконка вместо стандартного квадрата: `setIcon()` (снята) и `setSelectedIcon()` (нажата).
  * Расположение текста относительно квадрата: `setHorizontalTextPosition(SwingConstants.LEFT)`.
* **Изменения состояния и события:**
  * Программное управление: `cb.setSelected(true)` и проверка состояния `cb.isSelected()`.
  * Отслеживание кликов: используется слушатель `ItemListener` (срабатывает при любом изменении состояния) или `ActionListener` (только при клике пользователя).
* **Особенности:** Каждый `JCheckBox` работает независимо от других. Если нужно третье «промежуточное» состояние (indeterminate), в стандартном Swing его нет — приходится переопределять отрисовку или использовать сторонние библиотеки.
* **Простой пример:**
```java
JCheckBox checkBox = new JCheckBox("Включить режим", true);
checkBox.addItemListener(e -> {
    boolean isChecked = checkBox.isSelected();
    System.out.println("Режим включен: " + isChecked);
});
```

---

## 2. Как в Swing строится работа с компонентом переключатель, один из группы (`JRadioButton` + `ButtonGroup`)

* **Создание:** Создаются объекты `JRadioButton` для каждого варианта и объединяются в логический контейнер `ButtonGroup`, который следит за тем, чтобы активной была только одна кнопка.
* **Настройка внешнего вида:** Аналогична `JCheckBox` (`setFont()`, `setForeground()`, замена кружка через `setIcon()` и `setSelectedIcon()`). Для красивого размещения в окне кнопки обычно кладут на общую панель `JPanel` с менеджером компоновки `FlowLayout` или `BoxLayout`.
* **Изменения состояния и события:**
  * Программный выбор: `rb1.setSelected(true)`.
  * Проверка: `rb1.isSelected()` или через `group.getSelection()`.
  * Отслеживание: на каждую радиокнопку вешается `ActionListener` или `ItemListener`.
* **Особенности:** `ButtonGroup` — это **не** визуальный компонент, его нельзя добавить на форму (`panel.add(group)` выдаст ошибку). Он управляет только логикой, а сами кнопки добавляются на панель по отдельности.
* **Простой пример:**
```java
JRadioButton rb1 = new JRadioButton("Вариант 1", true);
JRadioButton rb2 = new JRadioButton("Вариант 2");
JRadioButton rb3 = new JRadioButton("Вариант 3");

ButtonGroup group = new ButtonGroup();
group.add(rb1);
group.add(rb2);
group.add(rb3);

rb1.addActionListener(e -> System.out.println("Выбран Вариант 1"));
```

---

## 3. Как в Swing строится работа с компонентом переключатель, несколько из группы (Группа `JCheckBox`)

* **Создание:** В Swing нет отдельного компонента «множественный переключатель» — для этого используется набор независимых `JCheckBox`, размещённых на одной панели (`JPanel`) с табличной сеткой `GridLayout`.
* **Настройка внешнего вида:** Панель-контейнер часто оформляется рамкой с заголовком: `panel.setBorder(BorderFactory.createTitledBorder("Выберите варианты"));`. Для выравнивания по сетке используется `new GridLayout(2, 2)` (2 строки, 2 столбца).
* **Изменения состояния и события:** Состояние каждого флажка проверяется отдельно (`cb.isSelected()`). Можно повесить один общий обработчик `ItemListener` на все флажки сразу и определять источник через `e.getSource()`.
* **Особенности:** В отличие от радиокнопок, флажки **не нужно** добавлять в `ButtonGroup`, иначе они потеряют возможность множественного выбора.
* **Простой пример:**
```java
JPanel panel = new JPanel(new GridLayout(2, 2));
JCheckBox cb1 = new JCheckBox("Вариант 1");
JCheckBox cb2 = new JCheckBox("Вариант 2", true);
JCheckBox cb3 = new JCheckBox("Вариант 3", true);
JCheckBox cb4 = new JCheckBox("Вариант 4");

panel.add(cb1); panel.add(cb2);
panel.add(cb3); panel.add(cb4);
```

---

## 4. Как в Swing строится работа с компонентом выпадающий список (`JComboBox`)

* **Создание:** Используется параметризованный класс `JComboBox<T>`. Элементы передаются массивом в конструктор или через модель `DefaultComboBoxModel`.
* **Настройка внешнего вида:**
  * Разрешить пользователю вводить свой текст вручную: `combo.setEditable(true)`.
  * Задать максимальное число видимых строк при раскрытии: `combo.setMaximumRowCount(5)`.
  * Кастомная отрисовка элементов (например, добавление иконок к пунктам): `combo.setRenderer(...)`.
* **Изменения состояния и события:**
  * Получить выбранный элемент: `combo.getSelectedItem()` или индекс `combo.getSelectedIndex()`.
  * Установить программно: `combo.setSelectedIndex(0)`.
  * Отслеживание выбора: `ActionListener` или `ItemListener`.
* **Особенности:** Если список редактируемый (`setEditable(true)`), `getSelectedItem()` может вернуть строку, которой изначально не было в списке.
* **Простой пример:**
```java
String[] items = {"Пункт A", "Пункт B", "Пункт C"};
JComboBox<String> comboBox = new JComboBox<>(items);

comboBox.addActionListener(e -> {
    String selected = (String) comboBox.getSelectedItem();
    System.out.println("Выбрано: " + selected);
});
```

---

## 5. Как в Swing строится работа с компонентом список, видно несколько строк (`JList`)

* **Создание:** Используется класс `JList<T>`, в который передаётся массив или `DefaultListModel<T>`. Обязательно оборачивается в `JScrollPane` для появления полосы прокрутки.
* **Настройка внешнего вида:**
  * Количество видимых строк без прокрутки: `list.setVisibleRowCount(5)`.
  * Режим выбора элементов: `list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION)` (можно выбрать несколько через Ctrl/Shift) или `SINGLE_SELECTION` (только один).
  * Цвет выделения: `list.setSelectionBackground(Color.LIGHT_GRAY)`.
* **Изменения состояния и события:**
  * Чтение выбора: `list.getSelectedValue()` (один) или `list.getSelectedValuesList()` (список всех выделенных).
  * Отслеживание изменений: `ListSelectionListener` (метод `valueChanged`).
* **Особенности:** Сам по себе `JList` не умеет прокручиваться — если не обернуть его в `new JScrollPane(list)`, длинный список просто обрежется по краям окна. При клике мышью событие `ListSelectionListener` срабатывает дважды (при нажатии и отпускании кнопки), поэтому в обработчике проверяют `if (!e.getValueIsAdjusting())`.
* **Простой пример:**
```java
String[] data = {"Строка 1", "Строка 2", "Строка 3", "Строка 4", "Строка 5"};
JList<String> list = new JList<>(data);
list.setVisibleRowCount(5);
JScrollPane scrollPane = new JScrollPane(list);

list.addListSelectionListener(e -> {
    if (!e.getValueIsAdjusting()) {
        System.out.println("Выбраны: " + list.getSelectedValuesList());
    }
});
```

---

## 6. Как в Swing строится работа с компонентом полоса с ползунком (`JSlider`)

* **Создание:** Используется класс `JSlider(ориентация, минимум, максимум, начальное_значение)`.
* **Настройка внешнего вида:**
  * Шаг больших и малых делений (рисок): `slider.setMajorTickSpacing(25)` и `slider.setMinorTickSpacing(5)`.
  * Включить отображение рисок и подписей цифр: `slider.setPaintTicks(true)` и `slider.setPaintLabels(true)`.
  * Прилипание ползунка строго к делениям: `slider.setSnapToTicks(true)`.
* **Изменения состояния и события:**
  * Получить или задать значение: `slider.getValue()` и `slider.setValue(50)`.
  * Отслеживание движения: `ChangeListener` (метод `stateChanged`).
* **Особенности:** По умолчанию деления и цифры скрыты — даже если задать шаг через `setMajorTickSpacing`, без вызова `setPaintTicks(true)` и `setPaintLabels(true)` они не появятся на экране.
* **Простой пример:**
```java
JSlider slider = new JSlider(JSlider.HORIZONTAL, 0, 100, 0);
slider.setMajorTickSpacing(25);
slider.setMinorTickSpacing(5);
slider.setPaintTicks(true);
slider.setPaintLabels(true);

slider.addChangeListener(e -> {
    System.out.println("Значение: " + slider.getValue());
});
```

---

## 7. Есть ли двойной ползунок среди компонентов Swing и как можно его реализовать

* **Наличие в Swing:** В стандартной библиотеке Swing **нет** готового компонента двойного ползунка (Range Slider) для выбора диапазона «от и до». Стандартный `JSlider` поддерживает только один бегунок.
* **Способы реализации:**
  1. **Кастомизация `JSlider`:** Создание собственного класса-наследника от `JSlider` и переопределение его UI-делегата (`BasicSliderUI`) с отрисовкой второго бегунка и обработкой перетаскивания мышью.
  2. **Готовые сторонние библиотеки:** Использование расширений для Swing, например **SwingX** (`JXMultiThumbSlider`) или **JIDE Common Layer** (`RangeSlider`).
  3. **Комбинация двух стандартных `JSlider` (простой способ):** Размещение двух обычных ползунков рядом с программным ограничением, чтобы левый ползунок не мог стать больше правого.
* **Простой пример (через два связанных `JSlider`):**
```java
JSlider minSlider = new JSlider(0, 100, 20);
JSlider maxSlider = new JSlider(0, 100, 80);

minSlider.addChangeListener(e -> {
    if (minSlider.getValue() > maxSlider.getValue()) {
        minSlider.setValue(maxSlider.getValue());
    }
});

maxSlider.addChangeListener(e -> {
    if (maxSlider.getValue() < minSlider.getValue()) {
        maxSlider.setValue(minSlider.getValue());
    }
});
```

---

## 8. Как в Swing строится работа с компонентом счётчик со стрелками (`JSpinner`)

* **Создание:** Используется класс `JSpinner` в связке с моделью данных (`SpinnerModel`). Для чисел применяется `SpinnerNumberModel(текущее, минимум, максимум, шаг)`. Также существуют модели для дат (`SpinnerDateModel`) и списков строк (`SpinnerListModel`).
* **Настройка внешнего вида:**
  * Формат отображения чисел (например, количество знаков после запятой): `JSpinner.NumberEditor editor = new JSpinner.NumberEditor(spinner, "0.00"); spinner.setEditor(editor);`.
  * Запретить ручной ввод с клавиатуры (оставить только стрелки): `((JSpinner.DefaultEditor) spinner.getEditor()).getTextField().setEditable(false);`.
* **Изменения состояния и события:**
  * Получить или задать значение: `spinner.getValue()` (возвращает `Object`, нужно приводить к `Integer` или `Double`) и `spinner.setValue(5)`.
  * Отслеживание изменений: `ChangeListener` (срабатывает при нажатии на стрелки или потере фокуса после ручного ввода).
* **Особенности:** Вся логика границ и шага хранится не в самом `JSpinner`, а в его модели (`SpinnerNumberModel`). Если пользователь введёт с клавиатуры число больше максимума и нажмёт Enter, модель автоматически вернёт старое корректное значение.
* **Простой пример:**
```java
SpinnerNumberModel model = new SpinnerNumberModel(5, 0, 100, 1);
JSpinner spinner = new JSpinner(model);

spinner.addChangeListener(e -> {
    int value = (int) spinner.getValue();
    System.out.println("Новое значение счётчика: " + value);
});
```
