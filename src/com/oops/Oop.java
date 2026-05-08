package com.oops;


  abstract class Animal {
    public void walker(){

    }
}

class Horse extends Animal {
    public void walk(){
        System.out.println("Horse has 4 leg");
    }
}

class Cat extends Animal {
    public void walk(){
        System.out.println("Cat has also walk in 4 leg");
    }
}


public class Oop {
    public static void main(){
        System.out.println("Hello oops!");

        Horse horse1 = new Horse();
        horse1.walk();

//        Animal animal1 = new Animal();
//        animal1.walk();

        horse1.walker();





        // in java there is 3 type of constructor and deconstructor - we don't write this because java has garbage collector
        //1. non-parameterised, parameterised, copy constructor

        //4 pillar
        //polymorphism
        //inheritance

        // getter and setter,  how can i access the private property

        //Encapsulation
        //abstraction   --> not pure abstract
        //interface --> pure abstract




        /* Please explain me what is difference between class, interface and abstract
        Class
            A class is a blueprint used to create objects. It can have implementation + state (variables).
        Abstract Class
            A class that cannot be instantiated and may contain abstract methods (no body) + concrete methods (with body).
        Interface
            A blueprint that defines only behavior (methods), not implementation (until Java 8+ default methods).


            +----------------------+-----------------------------+-----------------------------+-----------------------------+
            | Feature              | Class                       | Abstract Class              | Interface                   |
            +----------------------+-----------------------------+-----------------------------+-----------------------------+
            | Instantiation        | Yes                         | No                          | No                          |
            +----------------------+-----------------------------+-----------------------------+-----------------------------+
            | Methods              | Concrete methods            | Abstract + Concrete         | Abstract (default/static    |
            |                      |                             | methods                     | methods allowed)            |
            +----------------------+-----------------------------+-----------------------------+-----------------------------+
            | Variables            | Instance variables allowed  | Instance variables allowed  | Only public static final    |
            |                      |                             |                             | (constants)                 |
            +----------------------+-----------------------------+-----------------------------+-----------------------------+
            | Constructors         | Yes                         | Yes                         | No                          |
            +----------------------+-----------------------------+-----------------------------+-----------------------------+
            | Inheritance          | Single inheritance          | Single inheritance          | Multiple inheritance        |
            |                      | (extends one class)         | (extends one class)         | (implements many interfaces)|
            +----------------------+-----------------------------+-----------------------------+-----------------------------+
            | Access Modifiers     | All allowed                 | All allowed                 | Methods are public by       |
            |                      |                             |                             | default                     |
            +----------------------+-----------------------------+-----------------------------+-----------------------------+
            | Use Case             | General purpose             | Partial abstraction         | Full abstraction            |
            +----------------------+-----------------------------+-----------------------------+-----------------------------+



            Key Differences (Easy Way to Remember)
        1️⃣ Class
            Full implementation
            Used to create objects

        2️⃣ Abstract Class
            "IS-A + partial implementation"
            Use when classes share common logic

        3️⃣ Interface
            "CAN-DO (capability)"
            Defines behavior only



        A class provides full implementation, an abstract class provides partial abstraction, and an interface provides complete abstraction and supports multiple inheritance.

        💡 Pro Tip (Important)

        👉 Use this line to impress interviewer:
        Abstract class is used when classes share common behavior, whereas interface is used to define capabilities that can be implemented by unrelated classes.


        What is static keyword ??
        static means the member belongs to the class, not to the object

        1. Static method cannot access non-static directly
        2. Static can access only static members directly
            ✔️ Because no object exists
        3. Memory
            Static members stored in Method Area
            Only one copy exists

        Example:
            All students → same college name
            So college should be static

        Execution Order (Important)
            Static variables
            Static block
            main method
            Object creation


        Static keyword is used to define class-level members that are shared among all objects and can be accessed without creating an instance.

        Why main method is static?
        Answer:
            Because JVM calls main() without creating an object, so it must be static.


         */


    }
}
