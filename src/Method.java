class Method {
    public void main(){
        System.out.println("Hello method buddy!");


//        Predefined Method
        System.out.println(Math.random());
        System.out.println(Math.PI);

//        User-defined Method
        System.out.println("Greeting: "+sayHello());
        System.out.println("Sum: "+sum());


        Method obj1 = new Method();
        System.out.println("obj1: "+obj1);
        System.out.println("obj1: "+obj1.sayHello());

        System.out.println("obj1 hasCode : "+obj1.hashCode());
    }

    String sayHello(){
        return "Hello";
    }

    int sum(){
        return 5+5;
    }
}
