import java.util.*;

class WrapperClass {
    public static void main(){
        System.out.println("Hello Wrapper class !");

        int num = 56;
        System.out.println("Here num is the primitive: "+num);
        Integer newNum = num;
        System.out.println("Here newNum is object: "+newNum);
        System.out.println(newNum);


        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(6);

        System.out.println(list.getFirst());

        /*
        ArrayList is a class from Java Collections Framework (inside java.util package).
        It is a resizable array
        It stores elements in order
        It allows duplicate values
        It grows automatically when capacity is full
        <Integer> is called Generics.

        It means:
        👉 This ArrayList will store only Integer objects.

        = new ArrayList<>();
        new keyword: Creates an object in memory.

        ArrayList<>()
        Calls the constructor.
        <> is called the diamond operator.
        Java automatically understands it’s Integer type from the left side.

        Diamond Operator (<>) in Java
        It is used to avoid repeating generic type information when creating objects.
        Java automatically understands that the right side should also be Integer.
        */



        /* What is wrapper class ??
        wrapper classes allow primitive data types to be represented as objects.
        This enables primitives to be used in object-oriented features such as collections, generics, and APIs that require objects.
        Java provides wrapper classes for all eight primitive data types to support object-based operations.


        Why Wrapper Classes Are Needed
        Wrapper classes are required in Java for the following reasons:
            Java collections (ArrayList, HashMap, etc.) store only objects, not primitives.
            Wrapper objects allow primitives to be used in object-oriented features like methods, synchronization, and serialization.
            Objects support null values, while primitives do not.
            Wrapper classes provide utility methods such as compareTo(), equals(), and toString().


        Autoboxing and Unboxing
        The automatic conversion of primitive types to the object of their corresponding wrapper classes is known as autoboxing.
        For example: conversion of int to Integer, long to Long, double to Double, etc.
        */

    }
}
