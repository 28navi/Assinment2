package module5;

import java.util.Scanner;

public class p3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        try {
            if (age < 18) {
                throw new Exception("Age must be at least 18!");
            } else {
                System.out.println("You are eligible.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}