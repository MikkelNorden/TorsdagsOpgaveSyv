package utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileIO {

    public void readAndPrintFile(String path) {
        File file = new File(path);
        try {
            Scanner scanner = new Scanner(file);
            scanner.nextLine();
            while(scanner.hasNext()) {
                System.out.println(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Ingen fil fundet");
        }
    }

    public void readData(String path) {
        File file = new File(path);
        try {
            Scanner scanner = new Scanner(file);
            scanner.nextLine();
            while(scanner.hasNext()) {
                System.out.println(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Ingen fil fundet");
        }
    }
}