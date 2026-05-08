package com.strings;

public class Str {
    public static void main(String[] args){
        System.out.println("--------------------------String------------------------------");

        String name = "Parth";
        System.out.println(name);
        /*  Important Point (VERY IMPORTANT)
            👉 In Java, String is an object, not a primitive.
                Internally implemented using character array
                Belongs to java.lang package (no need to import)
        */

        String str = "Hello";
        str.concat(" World");
//        str = str.concat(" World");

        System.out.println(str);

        /* 🔥 String is IMMUTABLE (Most Asked Question)
            Immutable means: cannot be changed after creation

            Why?
                concat() creates a new object
                Original string is unchanged
        */


        //String Creation (2 Ways)
        //1️⃣ Using String Literal

        String s1 = "Java";
        String s2 = "Java";

        //👉 Stored in String Pool
        //✔️ Both refer to SAME object
        //👉 s1 == s2 → true

        //2️⃣ Using new Keyword
        String ss1 = new String("Java");
        String ss2 = new String("Java");

        //👉 Stored in Heap
        //❌ Different objects
        //👉 ss1 == ss2 → false


        //🔥 Difference: == vs .equals()
        String st1 = "Java";
        String st2 = new String("Java");

        System.out.println(st1 == st2);       // false
        System.out.println(st1.equals(st2));  // true

        //👉 == → compares reference
        //👉 .equals() → compares content





        //🔹 String Pool (Memory Concept)
        //👉 Special memory area inside heap

                String a = "Hello";
                String b = "Hello";

        //✔️ Only ONE object created
        //✔️ Both point to same memory


        String strMethod = "Java Programming";
        /*
        🔹 Common String Methods

            length() → 16
            charAt(0) → 'J'
            substring(0,4) → "Java"
            toUpperCase() → "JAVA PROGRAMMING"
            toLowerCase() → "java programming"
            contains("Java") → true
        */


        /*
        🔹 Mutable Alternatives (Important)
            Since String is immutable:

            👉 Use:
                StringBuilder (fast, not thread-safe)
                StringBuffer (thread-safe, slower)
        */

        //"What is String in Java?"
        //String is an immutable object in Java that represents a sequence of characters and is stored in the String pool for memory optimization.






        //🔹 Why String is Immutable in Java ??
        // Immutable means once a String object is created, its value cannot be changed.

        /*🔥 Main Reasons (Interview Focus)

            1️ Security 🔐 (Most Important)
                Strings are used in:
                    Database URLs
                    File paths
                    Class loading
                    Network connections

                ❗ Problem if mutable:
                    String url = "jdbc:mysql://localhost:3306/db";

                If someone changes it:
                    url = "jdbc:mysql://hacker-db:3306/db";

                👉 That’s a security risk
                ✔️ So immutability ensures values cannot be altered after creation.


            2️ String Pool Optimization 🚀
                    String s1 = "Java";
                    String s2 = "Java";

                 👉 Both point to same object (String Pool)
                    ✔️ Saves memory
                    ✔️ Improves performance

                 ❗ If mutable:
                    Changing s1 would also change s2
                    That would create bugs


             3️ Thread Safety 🧵
                    👉 Strings are shared between multiple threads

                    ✔️ Immutable → no synchronization needed
                    ✔️ Safe in multi-threading


             4️ Caching (HashCode) ⚡

                        👉 Strings are used in:
                            HashMap keys
                            HashSet

                            map.put("key", "value");
                        ✔️ Hashcode is cached

                        ❗ If mutable:
                            Hashcode changes
                            Data structure breaks


             5 Class Loading Safety 📦
                    Class.forName("com.app.Main");

                👉 If String changes → wrong class can load
                ✔️ Immutability prevents this




        Why String is immutable ??
        String is immutable to ensure security, enable String pool optimization, provide thread safety, and maintain consistent behavior in hashing and class loading.

        */



        /* Which one to use ??
        +-------------------+-----------------------------+-----------------------------+-----------------------------+
        | Feature           | String                      | StringBuilder               | StringBuffer                |
        +-------------------+-----------------------------+-----------------------------+-----------------------------+
        | Mutability        | Immutable                   | Mutable                     | Mutable                     |
        |                   | (new object on change)      | (modifies same object)      | (modifies same object)      |
        +-------------------+-----------------------------+-----------------------------+-----------------------------+
        | Thread Safety     | Yes (immutable)             | No                          | Yes (synchronized)          |
        +-------------------+-----------------------------+-----------------------------+-----------------------------+
        | Performance       | Slow                        | Fast                        | Slower than StringBuilder   |
        |                   | (creates new objects)       | (no new object creation)    | (due to synchronization)    |
        +-------------------+-----------------------------+-----------------------------+-----------------------------+
        | Memory Usage      | More                        | Less                        | Less                        |
        +-------------------+-----------------------------+-----------------------------+-----------------------------+
        | Synchronization   | Not required                | Not synchronized            | Synchronized                |
        +-------------------+-----------------------------+-----------------------------+-----------------------------+
        | Use Case          | Constant / fixed data       | Single-threaded operations  | Multi-threaded operations   |
        +-------------------+-----------------------------+-----------------------------+-----------------------------+
        | Example           | String s = "Hello";         | StringBuilder sb = new      | StringBuffer sb = new       |
        |                   |                             | StringBuilder("Hello");     | StringBuffer("Hello");      |
        +-------------------+-----------------------------+-----------------------------+-----------------------------+
        */








    }
}