package com.ary;

import java.util.Arrays;
import java.util.List;

public class AryMethod {
    public void main(){
        System.out.println("Welcome to the AryMethod !");

        String[] books = {"Life of Pie", "Good To Great", "Emergency", "To Cooked"};
        String fruits[] = {"banana", "apple", "watermelon"};

        int[] values = new int[5];
        values[1]=10;

        //if you no assigned any value - it shows by default value which is 0
        System.out.println(values[3]);


        int lenOfBooks = books.length;
        for (int i = 0; i < lenOfBooks ; i++) {
            System.out.println("using traditional for loop: "+books[i]);
        }
        for (String book: books){
            System.out.println("using enhanced for loop (for each): "+book);
        }


        //array of object
        Student[] arr;
        arr = new Student[3];

        arr[0] = new Student("parth", 1);
        arr[1] = new Student("kumar", 2);
        arr[2] = new Student("patel", 3);



//        Methods in Java Array Class

        int[] id = {10,4,57,5,9,1};
        int[] ids = {10,5,57,4,1,9};

        String[] name= {"Parth", "Patel", "Kumar", "okm"};
        String[] names= {"Parth", "Patel", "Kumar", "okm"};

        List<String> personName = Arrays.asList("Parth", "Rahul", "Amit");

        //asList
        System.out.println(Arrays.asList(ids));
        System.out.println(Arrays.asList(name));
        System.out.println(personName);
        /*
        This method converts an array into a list.
        When asList() is used with primitive arrays, it shows the memory reference of the array instead of the list contents.
        This happens because the asList() method returns a fixed-size list backed by the original array, and for primitive types like int[],
        it treats the array as an object, not as a list of values.

        Important: It is NOT a normal ArrayList ❗
        This is the biggest confusion.
        Arrays.asList() does NOT return:
            new ArrayList<>()
        It returns a fixed-size list backed by the array.

        You CANNOT Add or Remove Elements

        Internal Working
        Arrays.asList() returns:
            java.util.Arrays$ArrayList

        This is NOT java.util.ArrayList
        It is a private static inner class inside Arrays.
        This class:
            Extends AbstractList
            Stores reference to original array
            Does NOT support structural modification


        7 Array Backing Behavior (Very Important)
        If you change array → list changes, If you change list → array changes  : This is called backed by original array.


        8 Primitive Array Trap ⚠ (Very Important for Interviews)

        int[] numbers = {1, 2, 3};
        List<int[]> list = Arrays.asList(numbers);
        System.out.println(list.size());

        Output: 1

        why: ??
        Because asList() treats primitive array as a single object.

        Correct way:
        Integer[] numbers = {1, 2, 3};
        List<Integer> list = Arrays.asList(numbers);
            Or use:
        List<Integer> list = Arrays.stream(numbers).boxed().toList();


        9 How to Make It Modifiable ?
        If you want to add/remove:
            List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
            list.add("D"); // ✅ works
        This creates a REAL ArrayList


        10 Difference Between Arrays.asList() and List.of() (Java 9+)
        | Feature                        | Arrays.asList() | List.of() |
        | ------------------------------ | --------------- | --------- |
        | Fixed size                     | Yes             | Yes       |
        | Allow null                     | ✅ Yes           | ❌ No      |
        | Backed by array                | Yes             | No        |
        | Can modify element using set() | Yes             | ❌ No      |
        | Can add/remove                 | ❌ No            | ❌ No      |

        List.of() is better for immutable lists.


        11 Performance
            Very fast
            O(1) conversion
            No copying happens
            Just wraps array
          Memory efficient.


        12 Real Production Usage
            Quick List Creation
                List<String> roles = Arrays.asList("ADMIN", "USER");
            Method Argument Passing
                myService.process(Arrays.asList("A", "B"));
            Testing
                assertEquals(Arrays.asList("A", "B"), result);


        13 Interview
        Q1: Why can't we add elements?
            Because it returns a fixed-size list backed by array.

        Q2: What happens if we pass primitive array?
            It becomes a single element list.

        Q3: Difference between Arrays.asList() and new ArrayList<>()?
            new ArrayList<>() is fully modifiable.
            Arrays.asList() is fixed-size.

        Q4: Is it thread-safe?
            No

        Q5: Is this a real ArrayList?
            No
        */


        //binarySearch
        System.out.println(Arrays.binarySearch(ids, 7)); //here also u can specified from where you can start searching
        System.out.println(Arrays.binarySearch(name,"Patel"));
        /*
        binarySearch() is a method inside java.util.Arrays that searches for an element in a sorted array using the Binary Search algorithm.
        ⚠ IMPORTANT: The array MUST be sorted before calling binarySearch(). If string ⚠ Important: Strings must be sorted alphabetically.


        What If Array Is NOT Sorted ??
            Output will be unpredictable.
            Because Binary Search only works on sorted arrays.


        What If Element Is NOT Found ??
            int[] ids = {1, 3, 5, 7, 9};
            System.out.println(Arrays.binarySearch(ids, 6));
            output: -4

            why -4 ??
        Understanding Negative Return Value (Very Important)
            formula: return = -(insertion_point) - 1
            Insertion point = index where element SHOULD be inserted.

            example: searching for 6
            1, 3, 5, 7, 9

            Correct position should be at index 3
            So:
                return = -(3) - 1
                       = -4
            🔥 This is a VERY common interview question.

            Time Complexity (Important for Interviews)
            Binary Search: O(log n)
            linear Search: O(n)


            How It Works Internally (Concept)
            Binary Search logic:
                Take middle element
                Compare with target
                If target < mid → search left half
                If target > mid → search right half
                Repeat


            Important Advanced Points
            ✔ Works on primitive arrays
                int[]
                long[]
                double[]

            ✔ Works on Object arrays
                String[]
                Integer[]
                Custom objects (with Comparator)

        */


        //compare
        System.out.println(Arrays.compare(id, ids));
        System.out.println(Arrays.compare(name, names));
        /*
        here integer, when we have two identical array(both array have same index have same value) then it will return 0.
        This method returns the difference as an integer lexicographically (dictionary order).
        (Comparison happens index by index)
        Introduced in Java 9.

        It returns:
            0 → if arrays are equal
            Negative value → if first array is smaller
            Positive value → if first array is greater


        When Arrays Are Different
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 5};
        System.out.println(Arrays.compare(a, b));

        output: -2
        Why?
            Comparison happens index by index:
            1 == 1
            2 == 2
            3 < 5  → difference = 3 - 5 = -2

            So negative value returned.


        How Is It Different from Arrays.equals()?
        | Method             | Purpose                         |
        | ------------------ | ------------------------------- |
        | `Arrays.equals()`  | returns true/false              |
        | `Arrays.compare()` | returns ordering result (-,0,+) |


        How It Works Internally
        It compares:
            First element of both arrays
            If equal → move next
            If different → return difference
            If all equal → compare length
        This is called lexicographical comparison (dictionary order).


        Time Complexity
        O(n)


        🔥 Interview-Level Question
        Q: What is difference between:
            Arrays.equals()
            Arrays.compare()
            Arrays.deepEquals()

        Short Answer:
            equals → shallow equality
            compare → ordering
            deepEquals → nested arrays

        */


        //equals
        System.out.println(Arrays.equals(id, ids));
        System.out.println(Arrays.equals(name, names));
        /*
        Arrays.equals(a, b) checks:
        👉 Are both arrays exactly equal ?
        It returns:
            true ✅ if equal
            false ❌ if not equal


        What Does “Equal” Mean Here ?
        Two arrays are equal if:
            They have the same length
            Elements at each index are equal
            Order must be same


        Important: Why Not Use == ?
            System.out.println(id == ids);
        This checks:
            👉 Are both variables pointing to same memory?
        Not content comparison.


        Difference Between equals() and compare()
        | Method           | Returns    | Purpose        |
        | ---------------- | ---------- | -------------- |
        | Arrays.equals()  | true/false | Exact equality |
        | Arrays.compare() | - / 0 / +  | Ordering       |

        If arrays must match exactly → use equals
        If you need sorting logic → use compare

        */


        //sort
        Arrays.sort(id);
        System.out.println(Arrays.toString(id));
        Arrays.sort(name); //Sorted in dictionary (lexicographical) order.
        System.out.println(Arrays.toString(name));
        /*
        Arrays.sort() is used to sort arrays in ascending order. It modifies the original array (in-place sorting).

        //Sorting in Descending Order
        For primitive arrays ❌ directly not possible.
        For Object arrays ✅ using Comparator:
            Integer[] ids = {5, 2, 9, 1, 3};
            Arrays.sort(ids, Collections.reverseOrder());
            System.out.println(Arrays.toString(ids));

        ⚠ Important:    Descending only works with wrapper types (Integer, Double) not primitive (int).


        How Does Arrays.sort() Work Internally ??
        For primitive types (int, long, etc.)
            Uses:   Dual-Pivot QuickSort
            Time Complexity:    O(n log n)

        For Object arrays
            Uses:   TimSort
            (TimSort = Hybrid of MergeSort + InsertionSort)


        Partial Sorting (Range)
            Arrays.sort(ids, 1, 4);
            It sorts index 1 to 3 (end index exclusive).


        Using Comparator (More Advanced)
            Arrays.sort(arr, (a, b) -> b.marks - a.marks);
        This sorts in descending order.
        */


        //copyOf
        int[] newCopiedAry = Arrays.copyOf(ids, 10);
        System.out.println(Arrays.toString(newCopiedAry));
        String[] newCopiedAryy = Arrays.copyOf(name, 3);
        System.out.println(Arrays.toString(newCopiedAryy));


        String[] alpha = {"A", "B"};
        String[] newAplha = Arrays.copyOf(alpha, alpha.length);
        alpha[0] = "X";
        System.out.println(Arrays.toString(newAplha));


        int[] newNum = {10, 20, 30, 40, 50};
        int[] newCopiedNum = Arrays.copyOfRange(newNum, 1, 4);
        System.out.println(Arrays.toString(newCopiedNum));

        String[] str = {"A", "B", "C"};
        String[] newCopiedStr = Arrays.copyOfRange(str, 0, 2);
        names[0] = "X";
        System.out.println(Arrays.toString(newCopiedStr));
        /*
        copyOf() creates a new array by copying elements from an existing array. It does NOT modify the original array.
        Copies the specified array, truncating or padding with the default value (if necessary) so the copy has the specified length.
        you can increase and decreased the size


        Important: It Is Shallow Copy
        For primitive types → safe copy
        For objects → reference copy (not deep copy)

            Output: [A,B]
            Because String is immutable and array reference was copied.
            But if custom mutable object:
                Both arrays point to same object references.


        copyOfRange() (Very Important)
        Arrays.copyOfRange(array, fromIndex, toIndex);
            fromIndex → inclusive
            toIndex → exclusive

        Shallow Copy (Important)
            For primitive types → safe
            For object arrays → references copied

        Time Complexity
        O(n)


        Interview-Level Differences
        | Method             | Purpose             |
        | ------------------ | ------------------- |
        | copyOf             | Resize + copy       |
        | copyOfRange        | Copy part of array  |
        | clone()            | Copy same size only |
        | System.arraycopy() | Low-level fast copy |

        */


        //fill
        int[] fillAry = new int[10];
        Arrays.fill(fillAry,5);
        System.out.println(Arrays.toString(fillAry));

        //With Object References (Important ⚠)
        String[] newStrFill = new String[3];
        Arrays.fill(newStrFill, new String("Hello"));
        System.out.println(Arrays.toString(newStrFill));
        /*
        Assigns this fill value to each index of this arrays.
        Arrays.fill() is used to assign the same value to all elements of an array. It modifies the original array.

        Fill entire array:  Arrays.fill(array, value);
        Fill part of array: Arrays.fill(array, fromIndex, toIndex, value);
        Important:
            fromIndex → inclusive
            toIndex → exclusive


        With Object References (Important ⚠)
            All elements will reference the SAME object.
            For immutable types (like String) → safe.

            But for mutable objects:
                class Student {
                    int marks;
                }

                Student[] arr = new Student[3];

                Student s = new Student();
                Arrays.fill(arr, s);

              Now all positions point to same Student object.
              Changing one will affect all.
            🔥 This is important in interviews.


            Q: What happens with object arrays?
                Copies reference, not new objects.
        */


        //toString
        int[] newStr = {1, 2, 3, 4};
        System.out.println(newStr);

        /*
        It returns a string representation of the contents of this array.
        The string representation consists of a list of the array’s elements, enclosed in square brackets (“[]”).
        Adjacent elements are separated by the characters a comma followed by a space.

        In Java, if you print an array directly like this: [I@2f92e0f4
        Why?
            Because Java prints the memory reference, not the actual values.

        Solution: Arrays.toString()
        What it does:
            Converts array into a readable String
            Adds []
            Separates values with,


        How It Works Internally (Basic Idea)
        Arrays.toString(newStr):
            Loops through each element
            Converts each element to String
            Combas them into one String
            Returns a formatted string like [1, 2, 3]


        Intermediate Level – What About 2D Arrays?
        ⚠️ Important: Arrays.toString() does NOT work properly for 2D arrays.

        int[][] arr = {
            {1, 2},
            {3, 4}
        };
        System.out.println(Arrays.toString(arr));

        ❌ Output:   [[I@2f92e0f4, [I@28a418fc]
        Because each inner array is still treated as an object reference.


        Solution: Arrays.deepToString()
        System.out.println(Arrays.deepToString(arr));
        output: [[1, 2], [3, 4]]

        Rule:
            1D array → toString()
            Multi-dimensional array → deepToString()



        5. Advanced Level – What Actually Happens Internally?
        When you call:  Arrays.toString(arr);

        You're calling a static method from:
            📦 :contentReference[oaicite:0]{index=0} Java Library
            Class: :contentReference[oaicite:1]{index=1}

        Internally (simplified logic):
        public static String toString(int[] a) {
            if (a == null)
                return "null";

            int iMax = a.length - 1;
            if (iMax == -1)
                return "[]";

            StringBuilder b = new StringBuilder();
            b.append('[');

            for (int i = 0; ; i++) {
                b.append(a[i]);
                if (i == iMax)
                    return b.append(']').toString();
                b.append(", ");
            }
        }

        Important Concepts Used:
            StringBuilder (for performance)
            Looping
            Edge case handling (null, empty array)



        Performance Consideration
        Arrays.toString():
            Time Complexity → O(n)
            Space Complexity → O(n) (because it builds new String)

        For very large arrays (millions of elements), it can:
            Consume memory
            Slow down logging

        In production systems:
            Avoid printing huge arrays
            Print limited elements
            Or use logging frameworks


        Difference: arr.toString() vs Arrays.toString(arr)

        | Method                 | Output        | Why                   |
        | ---------------------- | ------------- | --------------------- |
        | `arr.toString()`       | `[I@28a418fc` | Object reference      |
        | `Arrays.toString(arr)` | `[1, 2, 3]`   | Human-readable format |


        Summary
        ✅ Use Arrays.toString() for:
            1D arrays
            Debugging
            Quick printing

        ✅ Use Arrays.deepToString() for:
        2D or multi-dimensional arrays

        ❌ Don’t use:
        array.toString();

        */


    }
}

//ArrayOfObject
class Student {
    String name;
    int id;

//    registration(String name, int id){
    Student(String name, int id){
        this.name = name;
        this.id = id;
    }
}

/* Array of Object
What is difference between this two line ?? registration and Student ??
Student is class name or method name ?? and why Student - method written in the capital inside the Student class ??

Student[] arr;
This line only declares a reference variable arr.
At this point:
    arr is not created
    It is null


arr = new Student[3];
Create array object (size = 3)
An array that can store 3 Student references is created.
But the objects inside it are still null.

Memory looks like this: arr → [ null, null, null ]

⚠ Important: Java does NOT automatically create objects inside the array.



✅ 1️ Is Student a class name or method name?
Student is a class name.

Inside this line: arr[0] = new Student("parth", 1);
Student is NOT a normal method. It is a constructor.


✅ What is a Constructor ??
Student(String name, int id){
    this.name = name;
    this.id = id;
}
above is Constructor

Constructor Rules:
    Constructor name must be SAME as class name
    Constructor does NOT have return type
    It runs automatically when object is created
    Used to create object


✅ 2️ Why is Student written in capital?
Very important concept 👇
In Java naming conventions:
| Type     | Naming Rule          | Example                    |
| -------- | -------------------- | -------------------------- |
| Class    | First letter CAPITAL | `Student`, `Employee`      |
| Method   | small first letter   | `getName()`, `printData()` |
| Variable | small first letter   | `name`, `id`               |

*/



/* Array
An array is a collection of elements of the same data type stored in contiguous memory locations.
It allows multiple values to be stored under a single name and accessed using an index.

Java arrays can hold both primitive types (like int, char, boolean, etc.) and objects (like String, Integer, etc.)
When we use arrays of primitive types, the elements are stored in contiguous locations. For non primitive types, references to items are stored at contiguous locations.
The first element of the array is at index 0.
After creating an array, its size is fixed; we can not change it.
Arrays have a fixed size once created. Use ArrayList or Vector for dynamically-sized collections
Memory for arrays is always allocated on the heap in Java.
The elements in the array allocated by new will automatically be initialized to zero (for numeric types), false (for boolean) or null (for reference types).
 */