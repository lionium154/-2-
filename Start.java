package musiccatalog;//авра
public class Start implements Runnable {
    public void run() {
        Store data = new Store();
        App app = new App(data);
        app.setVisible(true);}}