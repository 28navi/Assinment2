package module5;

class MyCustomException extends Exception {
    MyCustomException(String message) {
        super(message);
    }
}

public class p4 {
    public static void main(String[] args) {
        try {
            throw new MyCustomException("This is a custom exception!");
        } catch (MyCustomException e) {
            System.out.println(e.getMessage());
        }
    }
}