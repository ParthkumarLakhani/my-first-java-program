import java.util.Scanner;

public class SumOfTwoNumber {

    public void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter a First Number:");
        int num1 = sc.nextInt();
        System.out.println("Please Enter a Second Number:");
        int num2 = sc.nextInt();
        int sum = sum(num1, num2);
        System.out.println("sum of two num is:"+sum);
    }

    public int sum(int a, int b){
        return a+b;
    }

}
