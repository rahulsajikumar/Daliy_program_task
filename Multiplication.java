// 5. Write a Java program to print the multiplication table of a given number up to 10.


import java.util.Scanner;
class Multiplication{
public static void main(String[] args){
Scanner sc =new Scanner(System.in);
System.out.print("Enter a number: ");
int num = sc.nextInt();
System.out.println("Multiplication Table of " + num);
for(int i=1;i<=10;i++){
System.out.println(num + "x" + i + " = " +(num * i));
}
sc.close();
}
}