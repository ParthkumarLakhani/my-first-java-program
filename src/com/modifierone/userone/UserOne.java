package com.modifierone.userone;
import com.modifierone.adminone.AdminOne;


//SuperClass
class UserOne {
    String userOne = "I'm userOne";

     String sayHelloDefault(){
        return "say hello default";
    }

}



//SubClass
class UserTwoTester extends UserOne {
    public void main(){

        AdminOne adminOne1 = new AdminOne();
        System.out.println("Taking AdminOne: "+adminOne1.sayHelloPublic());
//        System.out.println("Taking AdminOne: "+adminOne1.sayHelloProtected());

    }
}

//class UserTwoTester extends AdminOne {
//    public void main(){
//
//        AdminOne adminOne1 = new AdminOne();
//        System.out.println("Taking AdminOne: "+adminOne1.sayHelloPublic());
//        System.out.println("Taking AdminOne: "+adminOne1.sayHelloProtected());
//
//    }
//}
