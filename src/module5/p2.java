package module5;

public class p2 {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3};
        try {
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds! " + e);
        } finally {
            System.out.println("Finally block always executes.");
        }
    }
}