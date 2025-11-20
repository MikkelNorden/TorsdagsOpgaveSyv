package supermarked.data;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.Scanner;

public class Vare {

    private String id;
    private String name;
    private LocalDate priceDate;
    private double price;
    private boolean isBudgetBrand;
    private double quantity;
    private String unit;
    private boolean isWeighted;
    private boolean isBio;
    private boolean isAvailable;

    public Vare(String id, String name, LocalDate priceDate, double price, boolean isBudgetBrand, double quantity, String unit, boolean isWeighted, boolean isBio, boolean isAvailable){
        this.id = id;
        this.name = name;
        this.priceDate = priceDate;
        this.price = price;
        this.isBudgetBrand = isBudgetBrand;
        this.quantity = quantity;
        this.unit = unit;
        this.isWeighted = isWeighted;
        this.isBio = isBio;
        this.isAvailable = isAvailable;
    }

    public void læsOgUdskrivVarer() {
        String priceString1 = "2023-11-08";
        priceDate = LocalDate.parse(priceString1);
    }

    public String toString() {
        return "ID: " + id + "\n" + "Name: " + name + "\n" + "PriceDate: " + priceDate + "\n" + "Price: " + price + "\n" + "IsBudgetBrand: " + isBudgetBrand + "\n" + "Quantity: " + quantity + "\n" + "Unit: " + unit + "\n" + "IsWeighted: " + isWeighted + "\n" + "IsBio: " + isBio + "\n" + "IsAvailable: " + isAvailable + "\n";
    }
}