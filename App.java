package musiccatalog;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class App extends JFrame implements ActionListener {
    private static final long serialVersionUID = 1L;
    private Store data;
    private JTabbedPane tabs;
    private JTable singerTable;
    private JTable poetTable;
    private JTable composerTable;
    private JTable workTable;
    private JTable recordTable;
    private DefaultTableModel singerModel;
    private DefaultTableModel poetModel;
    private DefaultTableModel composerModel;
    private DefaultTableModel workModel;
    private DefaultTableModel recordModel;
    private JComboBox<String> singerSortBox;
    private JComboBox<String> poetSortBox;
    private JComboBox<String> composerSortBox;
    private JComboBox<String> workTypeBox;
    private JComboBox<String> workSortBox;
    private JComboBox<String> recordGenreBox;
    private JComboBox<String> recordSortBox;
    private JComboBox<String> singerFilterBox;
    private JComboBox<String> poetFilterBox;
    private JComboBox<String> composerFilterBox;

    public App(Store data) {
        this.data = data;
        setTitle("Справочник произведений");
        setSize(1200, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        tabs = new JTabbedPane();
        add(tabs, BorderLayout.CENTER);
        makeMenu();
        makeSingerTab();
        makePoetTab();
        makeComposerTab();
        makeWorkTab();
        makeRecordTab();
        updateAll();}

    private void makeMenu() {
        JMenuBar bar = new JMenuBar();
        JMenu fileMenu = new JMenu("Файл");
        JMenu addMenu = new JMenu("Добавить");
        JMenuItem openItem = new JMenuItem("Открыть");
        openItem.setActionCommand("open");
        openItem.addActionListener(this);
        JMenuItem saveItem = new JMenuItem("Сохранить");
        saveItem.setActionCommand("save");
        saveItem.addActionListener(this);
        JMenuItem personItem = new JMenuItem("Человека");
        personItem.setActionCommand("add_person");
        personItem.addActionListener(this);
        JMenuItem workItem = new JMenuItem("Произведение");
        workItem.setActionCommand("add_work");
        workItem.addActionListener(this);
        JMenuItem recordItem = new JMenuItem("Запись");
        recordItem.setActionCommand("add_record");
        recordItem.addActionListener(this);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        addMenu.add(personItem);
        addMenu.add(workItem);
        addMenu.add(recordItem);
        bar.add(fileMenu);
        bar.add(addMenu);
        setJMenuBar(bar);}

    private void makeSingerTab() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel top = new JPanel();
        singerSortBox = new JComboBox<String>(new String[] {"Фамилия", "Дата рождения", "Пол", "Голос", "Кол-во записей"});
        JButton button = new JButton("Показать");
        button.setActionCommand("show_singers");
        button.addActionListener(this);
        top.add(new JLabel("Сортировка:"));
        top.add(singerSortBox);
        top.add(button);
        singerModel = new DefaultTableModel(
                new String[] { "Фамилия", "Имя", "Дата рождения", "Пол", "Голос", "Кол-во записей" },
                0);
        singerTable = new JTable(singerModel);
        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(singerTable), BorderLayout.CENTER);
        tabs.addTab("Певцы", panel);}

    private void makePoetTab() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel top = new JPanel();
        poetSortBox = new JComboBox<String>(new String[] {"Фамилия", "Дата рождения", "Пол", "Кол-во произведений"});
        JButton button = new JButton("Показать");
        button.setActionCommand("show_poets");
        button.addActionListener(this);
        top.add(new JLabel("Сортировка:"));
        top.add(poetSortBox);
        top.add(button);
        poetModel = new DefaultTableModel(
                new String[] { "Фамилия", "Имя", "Дата рождения", "Пол", "Кол-во произведений" },
                0);
        poetTable = new JTable(poetModel);
        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(poetTable), BorderLayout.CENTER);
        tabs.addTab("Поэты", panel);}

    private void makeComposerTab() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel top = new JPanel();
        composerSortBox = new JComboBox<String>(new String[] {"Фамилия", "Дата рождения", "Пол", "Жанр", "Наименование", "Кол-во произведений"});
        JButton button = new JButton("Показать");
        button.setActionCommand("show_composers");
        button.addActionListener(this);
        top.add(new JLabel("Сортировка:"));
        top.add(composerSortBox);
        top.add(button);
        composerModel = new DefaultTableModel(
                new String[] { "Фамилия", "Имя", "Дата рождения", "Пол", "Жанр", "Произведение", "Кол-во произведений" },
                0);
        composerTable = new JTable(composerModel);
        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(composerTable), BorderLayout.CENTER);
        tabs.addTab("Композиторы", panel);}

    private void makeWorkTab() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel top = new JPanel();
        workTypeBox = new JComboBox<String>(new String[] {"Все", "Популярная", "Классическая"});
        workSortBox = new JComboBox<String>(new String[] {"Наименование", "Дата создания", "Жанр"});
        JButton button = new JButton("Показать");
        button.setActionCommand("show_works");
        button.addActionListener(this);
        top.add(new JLabel("Тип:"));
        top.add(workTypeBox);
        top.add(new JLabel("Сортировка:"));
        top.add(workSortBox);
        top.add(button);
        workModel = new DefaultTableModel(
                new String[] { "Наименование", "Жанр", "Дата создания", "Поэты", "Композиторы", "Голоса" },
                0);
        workTable = new JTable(workModel);
        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(workTable), BorderLayout.CENTER);
        tabs.addTab("Произведения", panel);}

    private void makeRecordTab() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel top = new JPanel();
        recordGenreBox = new JComboBox<String>(new String[] {"Все", "джаз", "поп", "рок", "классическая"});
        recordSortBox = new JComboBox<String>(new String[] {"Наименование", "Дата создания", "Последняя дата записи"});
        singerFilterBox = new JComboBox<String>();
        poetFilterBox = new JComboBox<String>();
        composerFilterBox = new JComboBox<String>();
        JButton button = new JButton("Показать");
        button.setActionCommand("show_records");
        button.addActionListener(this);
        top.add(new JLabel("Жанр:"));
        top.add(recordGenreBox);
        top.add(new JLabel("Певец:"));
        top.add(singerFilterBox);
        top.add(new JLabel("Поэт:"));
        top.add(poetFilterBox);
        top.add(new JLabel("Композитор:"));
        top.add(composerFilterBox);
        top.add(new JLabel("Сортировка:"));
        top.add(recordSortBox);
        top.add(button);
        recordModel = new DefaultTableModel(
                new String[] {"Произведение", "Жанр", "Дата создания", "Дата записи", "Исполнители", "Поэты", "Композиторы", "Последняя запись"},
                0);
        recordTable = new JTable(recordModel);
        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(recordTable), BorderLayout.CENTER);
        tabs.addTab("Записи", panel);}

    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (command.equals("add_person")) {
            addPersonDialog();
        } else if (command.equals("add_work")) {
            addWorkDialog();
        } else if (command.equals("add_record")) {
            addRecordDialog();
        } else if (command.equals("save")) {
            saveFile();
        } else if (command.equals("open")) {
            openFile();
        } else if (command.equals("show_singers")) {
            updateSingerTable();
        } else if (command.equals("show_poets")) {
            updatePoetTable();
        } else if (command.equals("show_composers")) {
            updateComposerTable();
        } else if (command.equals("show_works")) {
            updateWorkTable();
        } else if (command.equals("show_records")) {
            updateRecordTable();}}

    private void addPersonDialog() {
        JTextField surnameField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField birthField = new JTextField();
        JComboBox<String> genderBox = new JComboBox<String>(new String[] {"Мужской", "Женский"});
        JComboBox<String> roleBox = new JComboBox<String>(new String[] {"Певец", "Поэт", "Композитор"});
        JComboBox<String> voiceBox = new JComboBox<String>(new String[] {"", "бас", "баритон", "тенор", "сопрано", "контральто"});
        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
        panel.add(new JLabel("Фамилия:"));
        panel.add(surnameField);
        panel.add(new JLabel("Имя:"));
        panel.add(nameField);
        panel.add(new JLabel("Дата рождения:"));
        panel.add(birthField);
        panel.add(new JLabel("Пол:"));
        panel.add(genderBox);
        panel.add(new JLabel("Роль:"));
        panel.add(roleBox);
        panel.add(new JLabel("Голос певца:"));
        panel.add(voiceBox);
        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Добавить человека",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            String role = String.valueOf(roleBox.getSelectedItem());
            Person person;
            if (role.equals("Певец")) {
                person = new Singer(
                        surnameField.getText(),
                        nameField.getText(),
                        birthField.getText(),
                        String.valueOf(genderBox.getSelectedItem()),
                        String.valueOf(voiceBox.getSelectedItem()));
            } else if (role.equals("Поэт")) {
                person = new Poet(
                        surnameField.getText(),
                        nameField.getText(),
                        birthField.getText(),
                        String.valueOf(genderBox.getSelectedItem()));
            } else {
                person = new Composer(
                        surnameField.getText(),
                        nameField.getText(),
                        birthField.getText(),
                        String.valueOf(genderBox.getSelectedItem()));}
            data.addPerson(person);
            updateAll();}}

    private void addWorkDialog() {
        JTextField titleField = new JTextField();
        JTextField dateField = new JTextField();
        JTextField voiceNeedField = new JTextField();
        JComboBox<String> genreBox = new JComboBox<String>(new String[] {
                "джаз",
                "поп",
                "рок",
                "классическая"});
        JList<Person> poetList = new JList<Person>(data.getPeopleByRole("Поэт"));
        poetList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JList<Person> composerList = new JList<Person>(data.getPeopleByRole("Композитор"));
        composerList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
        panel.add(new JLabel("Наименование:"));
        panel.add(titleField);
        panel.add(new JLabel("Жанр:"));
        panel.add(genreBox);
        panel.add(new JLabel("Дата создания:"));
        panel.add(dateField);
        panel.add(new JLabel("Поэты:"));
        panel.add(new JScrollPane(poetList));
        panel.add(new JLabel("Композиторы:"));
        panel.add(new JScrollPane(composerList));
        panel.add(new JLabel("Голоса для классики:"));
        panel.add(voiceNeedField);
        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Добавить произведение",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            String genre = String.valueOf(genreBox.getSelectedItem());
            String voiceNeed = "";
            if (genre.equals("классическая")) {
                voiceNeed = voiceNeedField.getText();
            }
            ArrayList<Person> poets = getSelectedPeople(poetList);
            ArrayList<Person> composers = getSelectedPeople(composerList);
            MusicWork work = new MusicWork(
                    titleField.getText(),
                    genre,
                    dateField.getText(),
                    poets,
                    composers,
                    voiceNeed);
            data.addWork(work);
            updateAll();}}

    private void addRecordDialog() {
        if (data.worksCount() == 0) {
            JOptionPane.showMessageDialog(this, "Сначала добавьте произведение.");
            return;}
        Person[] singers = data.getPeopleByRole("Певец");
        if (singers.length == 0) {
            JOptionPane.showMessageDialog(this, "Сначала добавьте певца.");
            return;}
        JComboBox<MusicWork> workBox = new JComboBox<MusicWork>(data.getWorksArray());
        JTextField dateField = new JTextField();
        JList<Person> singerList = new JList<Person>(singers);
        singerList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.add(new JLabel("Произведение:"));
        panel.add(workBox);
        panel.add(new JLabel("Дата исполнения:"));
        panel.add(dateField);
        panel.add(new JLabel("Исполнители:"));
        panel.add(new JScrollPane(singerList));
        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Добавить запись",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );
        if (result == JOptionPane.OK_OPTION) {
            MusicWork work = (MusicWork) workBox.getSelectedItem();
            ArrayList<Person> singersList = getSelectedPeople(singerList);
            MusicRecord record = new MusicRecord(work, singersList, dateField.getText());
            data.addRecord(record);
            updateAll();}}

    private ArrayList<Person> getSelectedPeople(JList<Person> list) {
        ArrayList<Person> result = new ArrayList<Person>();
        int[] indexes = list.getSelectedIndices();
        for (int i = 0; i < indexes.length; i++) {
            result.add(list.getModel().getElementAt(indexes[i]));}
        return result;}

    private void updateAll() {
        updateFilterBoxes();
        updateSingerTable();
        updatePoetTable();
        updateComposerTable();
        updateWorkTable();
        updateRecordTable();}

    private void updateFilterBoxes() {
        fillBox(singerFilterBox, data.getNamesByRole("Певец"));
        fillBox(poetFilterBox, data.getNamesByRole("Поэт"));
        fillBox(composerFilterBox, data.getNamesByRole("Композитор"));}

    private void fillBox(JComboBox<String> box, String[] arr) {
        if (box == null) {
            return;}
        box.removeAllItems();
        box.addItem("Все");
        for (int i = 0; i < arr.length; i++) {
            box.addItem(arr[i]);}
        box.setSelectedIndex(0);}

    private void updateSingerTable() {
        singerModel.setRowCount(0);
        Person[] arr = data.getPeopleByRole("Певец");
        String mode = String.valueOf(singerSortBox.getSelectedItem());
        sortSingers(arr, mode);
        for (int i = 0; i < arr.length; i++) {
            Person person = arr[i];
            singerModel.addRow(new Object[] {
                    person.getSurname(),
                    person.getName(),
                    person.getBirthDate(),
                    person.getGender(),
                    getPersonVoice(person),
                    String.valueOf(data.getSingerRecordCount(person))});}}

    private String getPersonVoice(Person person) {
        if (person instanceof Singer) {
            Singer singer = (Singer) person;
            return singer.getVoice();}
        return "";}

    private void updatePoetTable() {
        poetModel.setRowCount(0);
        Person[] arr = data.getPeopleByRole("Поэт");
        String mode = String.valueOf(poetSortBox.getSelectedItem());
        sortPoets(arr, mode);
        for (int i = 0; i < arr.length; i++) {
            Person person = arr[i];
            poetModel.addRow(new Object[] {
                    person.getSurname(),
                    person.getName(),
                    person.getBirthDate(),
                    person.getGender(),
                    String.valueOf(data.getPoetWorkCount(person))});}}

    private void updateComposerTable() {
        composerModel.setRowCount(0);
        ArrayList<ComposerLine> list = new ArrayList<ComposerLine>();
        Person[] composers = data.getPeopleByRole("Композитор");
        for (int i = 0; i < composers.length; i++) {
            Person composer = composers[i];
            boolean found = false;
            for (int j = 0; j < data.worksCount(); j++) {
                MusicWork work = data.getWork(j);
                for (int k = 0; k < work.getComposers().size(); k++) {
                    if (work.getComposers().get(k) == composer) {
                        list.add(new ComposerLine(composer, work));
                        found = true;}}}
            if (!found) {
                list.add(new ComposerLine(composer, null));}}
        ComposerLine[] arr = new ComposerLine[list.size()];
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);}
        String mode = String.valueOf(composerSortBox.getSelectedItem());
        sortComposerLines(arr, mode);
        for (int i = 0; i < arr.length; i++) {
            ComposerLine line = arr[i];
            String genre = "";
            String title = "";
            if (line.work != null) {
                genre = line.work.getGenre();
                title = line.work.getTitle();}
            composerModel.addRow(new Object[] {
                    line.person.getSurname(),
                    line.person.getName(),
                    line.person.getBirthDate(),
                    line.person.getGender(),
                    genre,
                    title,
                    String.valueOf(data.getComposerWorkCount(line.person))});}}

    private void updateWorkTable() {
        workModel.setRowCount(0);
        ArrayList<MusicWork> list = new ArrayList<MusicWork>();
        String type = String.valueOf(workTypeBox.getSelectedItem());
        for (int i = 0; i < data.worksCount(); i++) {
            MusicWork work = data.getWork(i);
            if (type.equals("Все")) {
                list.add(work);
            } else if (type.equals("Популярная")) {
                if (work.isPopular()) {
                    list.add(work);}
            } else if (type.equals("Классическая")) {
                if (work.isClassic()) {
                    list.add(work);}}}
        MusicWork[] arr = new MusicWork[list.size()];
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);}
        String mode = String.valueOf(workSortBox.getSelectedItem());
        sortWorks(arr, mode);
        for (int i = 0; i < arr.length; i++) {
            MusicWork work = arr[i];
            workModel.addRow(new Object[] {
                    work.getTitle(),
                    work.getGenre(),
                    work.getCreationDate(),
                    work.getPoetsText(),
                    work.getComposersText(),
                    work.getVoiceNeed()});}}

    private void updateRecordTable() {
        recordModel.setRowCount(0);
        ArrayList<MusicRecord> list = new ArrayList<MusicRecord>();
        String genre = String.valueOf(recordGenreBox.getSelectedItem());
        String singer = String.valueOf(singerFilterBox.getSelectedItem());
        String poet = String.valueOf(poetFilterBox.getSelectedItem());
        String composer = String.valueOf(composerFilterBox.getSelectedItem());
        for (int i = 0; i < data.recordsCount(); i++) {
            MusicRecord record = data.getRecord(i);
            if (recordOk(record, genre, singer, poet, composer)) {
                list.add(record);}}
        MusicRecord[] arr = new MusicRecord[list.size()];
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);}
        String mode = String.valueOf(recordSortBox.getSelectedItem());
        sortRecords(arr, mode);
        for (int i = 0; i < arr.length; i++) {
            MusicRecord record = arr[i];
            recordModel.addRow(new Object[] {
                    record.getWork().getTitle(),
                    record.getWork().getGenre(),
                    record.getWork().getCreationDate(),
                    record.getRecordDate(),
                    record.getSingersText(),
                    record.getWork().getPoetsText(),
                    record.getWork().getComposersText(),
                    data.getLastRecordDate(record.getWork())});}}

    private boolean recordOk(MusicRecord record, String genre, String singer, String poet, String composer) {
        if (!genre.equals("Все")) {
            if (!record.getWork().getGenre().equals(genre)) {
                return false;}}
        if (!singer.equals("Все")) {
            if (!hasPerson(record.getSingers(), singer)) {
                return false;}}
        if (!poet.equals("Все")) {
            if (!hasPerson(record.getWork().getPoets(), poet)) {
                return false;}}
        if (!composer.equals("Все")) {
            if (!hasPerson(record.getWork().getComposers(), composer)) {
                return false;}}
        return true;}

    private boolean hasPerson(ArrayList<Person> list, String name) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getFio().equals(name)) {
                return true;}}
        return false;}

    private void sortSingers(Person[] arr, String mode) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (compareSinger(arr[j], arr[j + 1], mode) > 0) {
                    Person temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;}}}}

    private int compareSinger(Person a, Person b, String mode) {
        if (mode.equals("Фамилия")) {
            return text(a.getSurname(), b.getSurname());}
        if (mode.equals("Дата рождения")) {
            return text(a.getBirthDate(), b.getBirthDate());}
        if (mode.equals("Пол")) {
            return text(a.getGender(), b.getGender());}
        if (mode.equals("Голос")) {
            return text(getPersonVoice(a), getPersonVoice(b));}
        if (mode.equals("Кол-во записей")) {
            return data.getSingerRecordCount(a) - data.getSingerRecordCount(b);}
        return 0;}

    private void sortPoets(Person[] arr, String mode) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (comparePoet(arr[j], arr[j + 1], mode) > 0) {
                    Person temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;}}}}

    private int comparePoet(Person a, Person b, String mode) {
        if (mode.equals("Фамилия")) {
            return text(a.getSurname(), b.getSurname());}
        if (mode.equals("Дата рождения")) {
            return text(a.getBirthDate(), b.getBirthDate());}
        if (mode.equals("Пол")) {
            return text(a.getGender(), b.getGender());}
        if (mode.equals("Кол-во произведений")) {
            return data.getPoetWorkCount(a) - data.getPoetWorkCount(b);}
        return 0;}

    private void sortComposerLines(ComposerLine[] arr, String mode) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (compareComposerLine(arr[j], arr[j + 1], mode) > 0) {
                    ComposerLine temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;}}}}

    private int compareComposerLine(ComposerLine a, ComposerLine b, String mode) {
        if (mode.equals("Фамилия")) {
            return text(a.person.getSurname(), b.person.getSurname());}
        if (mode.equals("Дата рождения")) {
            return text(a.person.getBirthDate(), b.person.getBirthDate());}
        if (mode.equals("Пол")) {
            return text(a.person.getGender(), b.person.getGender());}
        if (mode.equals("Кол-во произведений")) {
            return data.getComposerWorkCount(a.person) - data.getComposerWorkCount(b.person);}
        if (mode.equals("Жанр")) {
            return text(getLineGenre(a), getLineGenre(b));}
        if (mode.equals("Наименование")) {
            return text(getLineTitle(a), getLineTitle(b));}
        return 0;}

    private String getLineGenre(ComposerLine line) {
        if (line.work == null) {
            return "";}
        return line.work.getGenre();}

    private String getLineTitle(ComposerLine line) {
        if (line.work == null) {
            return "";}
        return line.work.getTitle();}

    private void sortWorks(MusicWork[] arr, String mode) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (compareWork(arr[j], arr[j + 1], mode) > 0) {
                    MusicWork temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;}}}}

    private int compareWork(MusicWork a, MusicWork b, String mode) {
        if (mode.equals("Наименование")) {
            return text(a.getTitle(), b.getTitle());}
        if (mode.equals("Дата создания")) {
            return text(a.getCreationDate(), b.getCreationDate());}
        if (mode.equals("Жанр")) {
            return text(a.getGenre(), b.getGenre());}
        return 0;}

    private void sortRecords(MusicRecord[] arr, String mode) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (compareRecord(arr[j], arr[j + 1], mode) > 0) {
                    MusicRecord temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;}}}}

    private int compareRecord(MusicRecord a, MusicRecord b, String mode) {
        if (mode.equals("Наименование")) {
            return text(a.getWork().getTitle(), b.getWork().getTitle());}
        if (mode.equals("Дата создания")) {
            return text(a.getWork().getCreationDate(), b.getWork().getCreationDate());}
        if (mode.equals("Последняя дата записи")) {
            return text(data.getLastRecordDate(a.getWork()), data.getLastRecordDate(b.getWork()));}
        return 0;}

    private int text(String a, String b) {
        return a.toLowerCase().compareTo(b.toLowerCase());}

    private void saveFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String fileName = chooser.getSelectedFile().getAbsolutePath();
            if (!fileName.endsWith(".dat")) {
                fileName = fileName + ".dat";}
            data.save(fileName);}}

    private void openFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String fileName = chooser.getSelectedFile().getAbsolutePath();
            data.load(fileName);
            updateAll();}}

    private static class ComposerLine {
        private Person person;
        private MusicWork work;

        private ComposerLine(Person person, MusicWork work) {
            this.person = person;
            this.work = work;}}}