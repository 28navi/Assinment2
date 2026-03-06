class Problem8 {
    public static void main(String[] args) {

        // 1️⃣ Using String (Immutable)
        String str = "Hello";
        str.concat(" World");  // This does NOT change str
        System.out.println("String result: " + str);  // Output: Hello

        // 2️⃣ Using StringBuilder (Mutable, Not Thread-safe)
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");   // Modifies the same object
        System.out.println("StringBuilder result: " + sb);  // Output: Hello World

        // 3️⃣ Using StringBuffer (Mutable, Thread-safe)
        StringBuffer sbf = new StringBuffer("Hello");
        sbf.append(" World");  //

    }}