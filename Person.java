package musiccatalog;
import java.io.Serializable;

public class Person implements Serializable {
    private String surname;
    private String name;
    private String birthDate;
    private String gender;

    public Person(String surname, String name, String birthDate, String gender) {
        this.surname = surname;
        this.name = name;
        this.birthDate = birthDate;
        this.gender = gender;}

    public String getSurname() {
        return surname;}

    public String getName() {
        return name;}

    public String getBirthDate() {
        return birthDate;}

    public String getGender() {
        return gender;}

    public String getFio() {
        return surname + " " + name;}

    public String getRole() {
        return "человек";}

    public String toString() {
        return getFio();}}

class Composer extends Person {

    public Composer(String surname, String name, String birthDate, String gender) {
        super(surname, name, birthDate, gender);}

    public String getRole() {
        return "Композитор";}}

class Poet extends Person {

    public Poet(String surname, String name, String birthDate, String gender) {
        super(surname, name, birthDate, gender);}

    public String getRole() {
        return "Поэт";}}

class Singer extends Person {
    private String voice;

    public Singer(String surname, String name, String birthDate, String gender, String voice) {
        super(surname, name, birthDate, gender);
        this.voice = voice;}

    public String getVoice() {
        return voice;}

    public String getRole() {
        return "Певец";}}