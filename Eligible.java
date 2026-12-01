//5). Write a Java program to check whether a person is eligible to vote based on age.

import java.util.Scanner;

class Eligible{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.print("Enter age: ");
int age =sc.nextInt();

if(age>=18){
System.out.println("you are eligible for vote");
}
else{
System.out.println("You are not eligible for vote");
}
sc.close();
}
}

