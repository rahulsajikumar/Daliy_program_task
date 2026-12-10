// 7. Write a program to handle invalid number input using try-catch.


import java.util.Scanner;
class InvalidNumber{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
try{
System.out.print("Enter a number: ");
int num = sc.nextInt();
System.out.println("Entered number is: " + num);
}
catch (Exception e) {
System.out.println("Invalid input! Please enter a valid number.");
}
sc.close();
}
}
