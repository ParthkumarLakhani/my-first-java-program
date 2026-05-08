package com.patterns;

import java.util.Scanner;

public class Patterns {
    public void main (){
        try {
            System.out.println("Hello Welcome To Patterns !!");
            Scanner sc = new Scanner(System.in);
            System.out.print("Please Enter a Number: ");
            int n = sc.nextInt();
            if(n<=0){
                throw new Exception("Please enter a num greater than 0");
            }
            System.out.println("Your num is "+n);




//          Solid Rectangle
//            for (int i = 1; i <= n ; i++) {
//                for (int j = 1; j <= n ; j++) {
//                    System.out.print("*");
//                }
//                System.out.println(" ");
//            }


//            Hollow Rectangle




//            Right Half Pyramid;
//            for (int i = 1; i <= n ; i++) {
//                for (int j = 1; j <= i; j++) {
//                    System.out.print("*");
//                }
//                System.out.println(" ");
//            }


//            Inverted Right Half Pyramid Pattern



//            Inverted Left Half Pyramid Pattern



//            Left Half Pyramid Pattern




            sc.close();
        } catch (Exception e) {
            System.out.println(""+e);
            throw new RuntimeException(e);
        }
    }
}
