package musiccatalog;
import java.io.Serializable;
import java.util.ArrayList;
public class MusicWork implements Serializable {
    private String title;
    private String genre;
    private String creationDate;
    private ArrayList<Person> poets;
    private ArrayList<Person> composers;
    private String voiceNeed;
    public MusicWork(String title, String genre, String creationDate,
                     ArrayList<Person> poets, ArrayList<Person> composers, String voiceNeed) {
        this.title = title;
        this.genre = genre;
        this.creationDate = creationDate;
        this.poets = poets;
        this.composers = composers;
        this.voiceNeed = voiceNeed;}
    public String getTitle() {
        return title;}
    public String getGenre() {
        return genre;}
    public String getCreationDate() {
        return creationDate;}
    public ArrayList<Person> getPoets() {
        return poets;}
    public ArrayList<Person> getComposers() {
        return composers;}
    public String getVoiceNeed() {
        return voiceNeed;}
    public String getPoetsText() {
        return peopleText(poets);}
    public String getComposersText() {
        return peopleText(composers);}
    public boolean isPopular() {
        if (genre.equals("джаз")) {
            return true;}
        if (genre.equals("поп")) {
            return true;}
        if (genre.equals("рок")) {
            return true;}
        return false;}
    public boolean isClassic() {
        return genre.equals("классическая");}
    private String peopleText(ArrayList<Person> list) {
        String text = "";
        for (int i = 0; i < list.size(); i++) {
            text = text + list.get(i).getFio();
            if (i < list.size() - 1) {
                text = text + ", ";}}
        return text;}
    public String toString() {
        return title;}}