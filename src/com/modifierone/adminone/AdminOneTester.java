package com.modifierone.adminone;

class AdminOneTester {

    String greeting(){
        System.out.println("sayHello method taken from the AdminOne: ");
        return "hello greeting";
    }
}


// Non-SubClass
class AdminTestThree extends AdminOneTester {
    public void main(){
        System.out.println("Hello same package with Non subclass !!");

        AdminOne adminOne1 = new AdminOne();

//        can I use here sayHelloDefault ??
        System.out.println("say default From AdminOne method: "+ adminOne1.sayHelloDefault());

//        can I use here sayHelloPrivate ??
//        System.out.println("say private from AdminOne method: "+adminOne1.sayHelloPrivate());

//        can I use here sayHelloProtected ??
        System.out.println("say protected from AdminOne method: "+adminOne1.sayHelloProtected());

//        can I use here sayHelloPublic ??
        System.out.println("say public from AminOne  method: "+adminOne1.sayHelloPublic());
    }
}
