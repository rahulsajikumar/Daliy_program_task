// 2).Read two integers from the user and print their sum.

import java.util.Scanner;
class SumOfNumber{
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    
    System.out.println("Enter first number");
    int a= sc.nextInt();
     
    System.out.println("Enter second number");
    int b= sc.nextInt();

    int sum= a+b;

     System.out.println("Sum = " + sum);
     sc.close();
}
}