class StaticMethod {
    public void main(){
        System.out.println("Hello Static Method !");
        TestOne.hello();
//        TestTwo.hello();
//        TestOne.testHello();

        TestOne obj1 = new TestOne();
        System.out.println(obj1.testHello());

        Person.instance();
    }
}

class TestOne{
    String a;

    static String hello() {
        System.out.println("Hello_Static");
        return "Hello Hello";
    }
    String testHello() {
        System.out.println("Hello Test Hello Static");
        System.out.println("they can access only static members (data and methods), and cannot access non-static members: "+hello());
        return "testhello";
    }

    //let's check can we use this keyword inside the static method ??
//    static void checkThisWithStatic(String a){
//        this.a = a;
//    }

}

class TestTwo{
    void hello() {
        System.out.println("Hello Test Two Static");
    }
}



/* Static Method
Static methods belong to the class, not the object. They can be called without creating an object.
Since static methods are not object-specific, they can access only static members (data and methods), and cannot access non-static members.
*/



class Name {
    String name = "";

    void firstName(String name){
        this.name = name;
    }
}

class Person {
    public static void instance(){
        Name p1 = new Name();
        p1.firstName("parth kumar");
        System.out.println("Hello p1 obj: "+ p1.name);
    }
}



/* Instance Method
An Instance method belongs to an object.
    Need to create an instance of the class to call.
    Can access instance variables, other instance methods, and static members of the class.
    Have access to this reference, which points to the current object.
*/


/* What is difference between static method and instance method ??

| Feature                 | Static Method                                                | Instance Method                                                          |
| ----------------------- | ------------------------------------------------------------ | ------------------------------------------------------------------------ |
| **Definition**          | Declared using the `static` keyword. Belongs to the class.   | Declared without `static`. Belongs to an object (instance) of the class. |
| **Object Creation**     | No need to create an object to call it.                      | Requires an object to invoke it.                                         |
| **How to Call**         | `ClassName.methodName()`                                     | `objectName.methodName()`                                                |
| **Access to Variables** | Can access only static variables directly.                   | Can access both static and instance variables.                           |
| **Access to Methods**   | Can call only static methods directly.                       | Can call both static and instance methods.                               |
| **this Keyword**        | Cannot use `this` keyword.                                   | Can use `this` to refer to current object.                               |
| **Memory Allocation**   | Loaded once per class in memory.                             | Each object gets its own copy of instance members.                       |
| **Polymorphism**        | Cannot be overridden (only hidden). No runtime polymorphism. | Can be overridden. Supports runtime polymorphism.                        |
| **Use Case**            | Utility/helper methods (e.g., `Math.max()`).                 | Object-specific behavior (e.g., `student.getName()`).                    |

*/