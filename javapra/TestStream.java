package javapra;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Fruit {
    String name;
    int calories;
    int price;
    String color;
 
    public Fruit(String name, int calories, int price, String color) {
        this.name = name;
        this.calories = calories;
        this.price = price;
        this.color = color;
    }
 
    @Override
    public String toString() {
        return name + " (" + color + ", " + calories + " cal, ₹" + price + ")";
    }
}
 
class News {
    int newsId;
    String postedByUser;
    String commentByUser;
    String comment;
 
    public News(int newsId, String postedByUser, String commentByUser, String comment) {
        this.newsId = newsId;
        this.postedByUser = postedByUser;
        this.commentByUser = commentByUser;
        this.comment = comment;
    }
}
 
class Trader {
    String name;
    String city;
 
    public Trader(String name, String city) {
        this.name = name;
        this.city = city;
    }
 
    @Override
    public String toString() {
        return name + " (" + city + ")";
    }
}
 
class Transaction {
    Trader trader;
    int year;
    int value;
 
    public Transaction(Trader trader, int year, int value) {
        this.trader = trader;
        this.year = year;
        this.value = value;
    }
 
    @Override
    public String toString() {
        return trader.name + " - " + year + " : ₹" + value;
    }
}

public class TestStream {
    public static void main(String[] args) {
 
        // Sample Data
        List<Fruit> fruits = Arrays.asList(
            new Fruit("Apple", 95, 120, "Red"),
            new Fruit("Banana", 105, 40, "Yellow"),
            new Fruit("Orange", 80, 60, "Orange"),
            new Fruit("Cherry", 50, 200, "Red"),
            new Fruit("Mango", 150, 100, "Yellow")
        );
 
        List<News> newsList = Arrays.asList(
            new News(1, "User1", "UserA", "This is budget news"),
            new News(1, "User2", "UserB", "Budget is important"),
            new News(2, "User3", "UserC", "Other comment"),
            new News(2, "User4", "UserA", "Budget discussion"),
            new News(3, "User5", "UserD", "General comment")
        );
 
        Trader t1 = new Trader("Ramesh", "Pune");
        Trader t2 = new Trader("Suresh", "Mumbai");
        Trader t3 = new Trader("Mahesh", "Delhi");
        Trader t4 = new Trader("Ganesh", "Indore");
 
        List<Transaction> transactions = Arrays.asList(
            new Transaction(t1, 2011, 300),
            new Transaction(t2, 2012, 1000),
            new Transaction(t3, 2011, 400),
            new Transaction(t4, 2011, 710),
            new Transaction(t1, 2012, 700)
        );
 
        // 1. Low calorie fruits (<100) sorted by calories descending
        System.out.println("1: " + fruits.stream()
            .filter(f -> f.calories < 100)
            .sorted(Comparator.comparingInt(Fruit -> Fruit.calories))
            .map(f -> f.name)
            .collect(Collectors.toList()));
 
        // 2. Color wise list of fruit names
        System.out.println("2: " + fruits.stream()
            .collect(Collectors.groupingBy(f -> f.color,
                Collectors.mapping(f -> f.name, Collectors.toList()))));
 
        // 3. Only RED fruits sorted by price ascending
        System.out.println("3: " + fruits.stream()
            .filter(f -> f.color.equalsIgnoreCase("Red"))
            .sorted(Comparator.comparingInt(f -> f.price))
            .map(f -> f.name)
            .collect(Collectors.toList()));
 
        // 4. newsId with max comments
        System.out.println("4: " + newsList.stream()
            .collect(Collectors.groupingBy(n -> n.newsId, Collectors.counting()))
            .entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .get().getKey());
 
        // 5. Count word 'budget' in comments
        System.out.println("5: " + newsList.stream()
            .map(n -> n.comment.toLowerCase())
            .mapToInt(c -> c.split("budget", -1).length - 1)
            .sum());
 
        // 6. User who posted max comments
        System.out.println("6: " + newsList.stream()
            .collect(Collectors.groupingBy(n -> n.commentByUser, Collectors.counting()))
            .entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .get().getKey());
 
        // 7. commentByUser wise number of comments
        System.out.println("7: " + newsList.stream()
            .collect(Collectors.groupingBy(n -> n.commentByUser, Collectors.counting())));
 
        // 8. Transactions in 2011 sorted by value
        System.out.println("8: " + transactions.stream()
            .filter(t -> t.year == 2011)
            .sorted(Comparator.comparingInt(t -> t.value))
            .collect(Collectors.toList()));
 
        // 9. Unique cities of traders
        System.out.println("9: " + transactions.stream()
            .map(t -> t.trader.city)
            .distinct()
            .collect(Collectors.toList()));
 
        // 10. Traders from Pune sorted by name
        System.out.println("10: " + transactions.stream()
            .map(t -> t.trader)
            .filter(tr -> tr.city.equalsIgnoreCase("Pune"))
            .distinct()
            .sorted(Comparator.comparing(tr -> tr.name))
            .collect(Collectors.toList()));
 
        // 11. String of all traders' names sorted alphabetically
        System.out.println("11: " + transactions.stream()
            .map(t -> t.trader.name)
            .distinct()
            .sorted()
            .collect(Collectors.joining(", ")));
 
        // 12. Any traders based in Indore?
        System.out.println("12: " + transactions.stream()
            .anyMatch(t -> t.trader.city.equalsIgnoreCase("Indore")));
 
        // 13. Transactions' values from traders in Delhi
        System.out.println("13: " + transactions.stream()
            .filter(t -> t.trader.city.equalsIgnoreCase("Delhi"))
            .map(t -> t.value)
            .collect(Collectors.toList()));
 
        // 14. Highest value of transactions
        System.out.println("14: " + transactions.stream()
            .mapToInt(t -> t.value)
            .max()
            .getAsInt());
 
        // 15. Transaction with smallest value
        System.out.println("15: " + transactions.stream()
            .min(Comparator.comparingInt(t -> t.value))
            .get());
    }
}