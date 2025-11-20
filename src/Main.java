import supermarked.Robot;
import supermarked.Supermarked;
import supermarked.data.Vare;
import utility.FileIO;

public class Main {

    public static void main(String[] args) {
        Robot robot = new Robot();
        FileIO io = new FileIO();
        //Vare vare = new Vare();
        //io.readAndPrintFile("data/varer.csv");
        Supermarked supermarked = new Supermarked();
        supermarked.opretVarer();
    }
}