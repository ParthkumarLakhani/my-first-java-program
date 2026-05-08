package com.modifierone.adminone;

//SuperClass
public class AdminOne {
    String adminOne = "I'm adminOne";

    String sayHelloDefault(){
        return "Say Hello Default!!";
    }

    private String sayHelloPrivate(){
        return "Say Hello private!!";
    }

    protected String sayHelloProtected(){
        return "Say Hello protected!!";
    }

    public String sayHelloPublic(){
        return "Say Hello public!!";
    }

    void generalModifier(){
        System.out.println("Written inside the class-all method access");

        System.out.println(sayHelloDefault());
        System.out.println(sayHelloPrivate());
        System.out.println(sayHelloProtected());
        System.out.println(sayHelloPublic());

        System.out.println("Above all method access bcz written in the class");
    }
}



//SubClass
class AdminTwoTester extends AdminOne{
    public void main(){
        System.out.println("Hello bhai same package with subclass !!");

//        can I use sayHelloDefault ??
        System.out.println("This is default method sayHelloDefault: "+sayHelloDefault());

//        can I use sayHelloPrivate ??
//        System.out.println("This is private method sayHelloPrivate: "+sayHelloPrivate());

//        can I use sayHelloProtected ??
        System.out.println("This is protected method sayHelloProtected: "+sayHelloProtected());

//        can I use sayHelloPublic ??
        System.out.println("This is public method sayHelloPublic: "+sayHelloPublic());


        //general method
//        System.out.println(generalModifier());
    }
}



/* Why can’t I use private or protected before a class like this ??
private class AdminOne { }   ❌
protected class AdminOne { } ❌

Because top-level classes in Java can only be:
    public
    default (no modifier)

They CANNOT be:
    private
    protected



Why Is That?
Java rule:
    A top-level class must be visible to the outside world or at least inside the package.


Important Rule
There are 2 types of classes in Java:

1 Top-Level Class
    public class AdminOne {
    }
    or
    public class AdminOne {
    }

Allowed modifiers:
| Modifier  | Allowed? |
| --------- | -------- |
| public    | ✅ Yes    |
| default   | ✅ Yes    |
| private   | ❌ No     |
| protected | ❌ No     |



2 Inner (Nested) Class
public class AdminOne {

    private class InnerClass {
    }
}

Now you CAN use:
| Modifier  | Allowed? |
| --------- | -------- |
| public    | ✅ Yes    |
| private   | ✅ Yes    |
| protected | ✅ Yes    |
| default   | ✅ Yes    |

*/