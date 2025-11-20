package supermarked;

import supermarked.data.Vare;
import utility.FileIO;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.Scanner;

public class Supermarked {

    public void opretVarer() {
        FileIO io = new FileIO();
        File file = new File("data/varer.csv");
        int i = 1;
        try {
            Scanner scanner = new Scanner(file);
            scanner.useDelimiter("[;\n\r]+");
            String header = scanner.nextLine();
            while (scanner.hasNext()) {
                String id = scanner.next();
                String name = scanner.next();
                String priceDateString = scanner.next();
                LocalDate priceDate = LocalDate.parse(priceDateString);
                String priceString = scanner.next();
                double price = Double.parseDouble(priceString);
                String isBudgetBrandString = scanner.next();
                boolean isBudgetBrand = isBudgetBrandString.equals("true");
                String quantityString = scanner.next();
                double quantity = Double.parseDouble(quantityString);
                String unit = "undefined";
                if(!scanner.hasNext("false") && !scanner.hasNext("true")) {
                    unit = scanner.next();
                }
                String isWeightedString = scanner.next();
                boolean isWeighted = isWeightedString.equals("true");
                String isBioString = scanner.next();
                boolean isBio = isBioString.equals("true");
                String isAvailableString = scanner.next();
                boolean isAvailable = isAvailableString.equals("true");
                Vare vare = new Vare(id, name, priceDate, price, isBudgetBrand, quantity, unit, isWeighted, isBio, isAvailable);
                System.out.println(vare);
                i++;
                if(i > 500) {
                    break;
                }
            }
        } catch(FileNotFoundException e) {
            System.out.println("Ingen fil");
        }
    }
}