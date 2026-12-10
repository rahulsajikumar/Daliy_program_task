// 9. Write a program that accepts two numbers and handles division by zero using exception handling.

import java.util.Scanner;
class DivisionDemo{
public static void main(String[] args){
Scanner sc =new Scanner(System.in);
try{
System.out.print("Enter first number: ");
int a =sc.nextInt();
System.out.print("Enter second number: ");
int b =sc.nextInt();
int result = a/b;
System.out.println("division result: "+ result);
}
catch(ArithmeticException e){
System.out.println("Error: Cannot divide by zero!");
}
sc.close();
}
}