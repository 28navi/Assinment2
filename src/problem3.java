class Problem3 {
    public static void main(String[] args) {

        String s = "Hello";
        System.out.println("Original String: " + s);

        s.concat(" World");   // trying to modify string

        System.out.println("After concat(): " + s);

        s = s.concat(" World");  // assigning new string
        System.out.println("After assigning concat(): " + s);
    }
}