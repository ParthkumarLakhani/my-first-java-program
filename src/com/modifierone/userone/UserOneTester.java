package com.modifierone.userone;

import com.modifierone.adminone.AdminOne;

//SuperClass
class UserOneTester {
    String greeting(){
        System.out.println("sayHello method taken from the UserOneTester: ");
        return "hello greeting";
    }
}


//Non-SubClass
class UserTestThree extends UserOneTester {
    public void main(){
        AdminOne adminOne1 = new AdminOne();
        System.out.println("taking another AdminOne: "+adminOne1.sayHelloPublic());
//        System.out.println("taking another AdminOne: "+adminOne1.sayHelloProtected());
    }
}
