public class problem6 {
        static int count = 0;   // static variable

        static void display() {   // static method
            count++;
            System.out.println("Count value: " + count);
        }

        public static void main(String[] args) {

            display();
            display();
            display();
        }
    }

