//2). Write a Java program to check whether a number is divisible by both 3 and 5.

import java.util.Scanner;

class DivisibleCheck{
public static void main(String[] args){
Scanner sc =new Scanner(System.in);

System.out.print("Enter number: ");
int num =sc.nextInt();

if(num%3==0 && num%5==0){
System.out.println(num + "is divisible by 3 and 5");
}
else{
System.out.println(num + "is not divisible by 3 and 5");
}
sc.close();
}
}