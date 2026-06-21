package musiccatalog;
import javax.swing.JOptionPane;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class Store implements Serializable {
    private ArrayList<Person> people;
    private ArrayList<MusicWork> works;
    private ArrayList<MusicRecord> records;
    public Store() {
        people = new ArrayList<Person>();
        works = new ArrayList<MusicWork>();
        records = new ArrayList<MusicRecord>();}
    public void addPerson(Person person) {
        people.add(person);}
    public void addWork(MusicWork work) {
        works.add(work);}
    public void addRecord(MusicRecord record) {
        records.add(record);}
    public int peopleCount() {
        return people.size();}
    public int worksCount() {return works.size();}
    public int recordsCount() {
        return records.size();}
    public Person getPerson(int index) {
        return people.get(index);}
    public MusicWork getWork(int index) {
        return works.get(index);}
    public MusicRecord getRecord(int index) {
        return records.get(index);}
    public Person[] getPeopleByRole(String role) {
        int count = 0;
        for (int i = 0; i < people.size(); i++) {
            if (people.get(i).getRole().equals(role)) {
                count++;}}
        Person[] result = new Person[count];
        int index = 0;
        for (int i = 0; i < people.size(); i++) {
            if (people.get(i).getRole().equals(role)) {
                result[index] = people.get(i);
                index++;}}
        return result;}
    public String[] getNamesByRole(String role) {
        Person[] arr = getPeopleByRole(role);
        String[] result = new String[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = arr[i].getFio();}
        return result;}
    public MusicWork[] getWorksArray() {
        MusicWork[] result = new MusicWork[works.size()];
        for (int i = 0; i < works.size(); i++) {
            result[i] = works.get(i);}
        return result;}
    public int getSingerRecordCount(Person singer) {
        int count = 0;
        for (int i = 0; i < records.size(); i++) {
            MusicRecord record = records.get(i);
            for (int j = 0; j < record.getSingers().size(); j++) {
                if (record.getSingers().get(j) == singer) {
                    count++;
                    break;}}}
        return count;}
    public int getPoetWorkCount(Person poet) {
        int count = 0;
        for (int i = 0; i < works.size(); i++) {
            MusicWork work = works.get(i);
            for (int j = 0; j < work.getPoets().size(); j++) {
                if (work.getPoets().get(j) == poet) {
                    count++;
                    break;}}}
        return count;}

    public int getComposerWorkCount(Person composer) {
        int count = 0;
        for (int i = 0; i < works.size(); i++) {
            MusicWork work = works.get(i);
            for (int j = 0; j < work.getComposers().size(); j++) {
                if (work.getComposers().get(j) == composer) {
                    count++;
                    break;}}}
        return count;}
    public String getLastRecordDate(MusicWork work) {
        String lastDate = "";
        for (int i = 0; i < records.size(); i++) {
            MusicRecord record = records.get(i);
            if (record.getWork() == work) {
                if (lastDate.equals("")) {
                    lastDate = record.getRecordDate();
                } else {
                    if (record.getRecordDate().compareTo(lastDate) > 0) {
                        lastDate = record.getRecordDate();}}}}
        return lastDate;}
    public void save(String fileName) {
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName));
            out.writeObject(this);
            out.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Ошибка сохранения: " + e.getMessage());}}

    public void load(String fileName) {
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName));
            Store newStore = (Store) in.readObject();
            in.close();
            people = newStore.people;
            works = newStore.works;
            records = newStore.records;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Ошибка загрузки: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Ошибка чтения файла: " + e.getMessage());}}}