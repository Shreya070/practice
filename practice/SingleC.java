package practice;

class MySingleton {
    private static MySingleton instance;

    private MySingleton() {
        // Private constructor
    }

    public static MySingleton getInstance() {
        if (instance == null) {
            instance = new MySingleton();
        }
        return instance;
    }
}

public class SingleC {
    public static void main(String[] args) {
        MySingleton singleton1 = MySingleton.getInstance();
        MySingleton singleton2 = MySingleton.getInstance();

        // Both singleton1 and singleton2 will refer to the same instance
        System.out.println(singleton1 == singleton2); // Output: true
    }
}