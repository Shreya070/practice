package javapra;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class PriceMenu {
    private static final Path PRICE_FILE = Path.of("prices.txt");
    private static final Path TOTAL_FILE = Path.of("total.txt");
 
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("Select your option (1: Insert New Price, 2: View Purchase Total, 3: Exit)");
            choice = sc.nextInt();
 
            switch (choice) {
                case 1 -> insertPrices(sc);
                case 2 -> viewTotal();
                case 3 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid option!");
            }
        } while (choice != 3);
    }
 
    private static void insertPrices(Scanner sc) throws IOException {
        var more = "Yes";
        while (more.equalsIgnoreCase("Yes")) {
            System.out.print("Insert price: ");
            var price = sc.nextInt();
            Files.writeString(PRICE_FILE, price + System.lineSeparator(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            System.out.println("Price has been saved to the file");
 
            System.out.print("Do you want to enter price for more items? (Yes/No): ");
            more = sc.next();
        }
 
      
        var total = Files.readAllLines(PRICE_FILE).stream()
                         .mapToInt(Integer::parseInt).sum();
        Files.writeString(TOTAL_FILE, String.valueOf(total), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }
 
    private static void viewTotal() throws IOException {
        if (Files.exists(TOTAL_FILE)) {
            String total = Files.readString(TOTAL_FILE);
            System.out.println("Total Price of all items is: " + total);
        } else {
            System.out.println("No total available. Please insert prices first.");
        }
    }
}