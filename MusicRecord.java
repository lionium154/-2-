package musiccatalog;

import java.io.Serializable;
import java.util.ArrayList;

public class MusicRecord implements Serializable {

    private MusicWork work;
    private ArrayList<Person> singers;
    private String recordDate;

    public MusicRecord(MusicWork work, ArrayList<Person> singers, String recordDate) {
        this.work = work;
        this.singers = singers;
        this.recordDate = recordDate;
    }

    public MusicWork getWork() {
        return work;
    }

    public ArrayList<Person> getSingers() {
        return singers;
    }

    public String getRecordDate() {
        return recordDate;
    }

    public String getSingersText() {
        String text = "";

        for (int i = 0; i < singers.size(); i++) {
            text = text + singers.get(i).getFio();

            if (i < singers.size() - 1) {
                text = text + ", ";
            }
        }

        return text;
    }

    public String toString() {
        return work.getTitle() + " " + recordDate;
    }
}