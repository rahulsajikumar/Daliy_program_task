// 1). Write a Java program to check whether a number is positive, negative or zero.

import java.util.Scanner;

class NumberCheck{
public static void main(String[] args){
Scanner sc= new Scanner(System.in);

System.out.print("Enter number: ");
int num =sc.nextInt();
if(num>0){
System.out.println("Number is positive");
}
else if(num<0){
System.out.println("Number is negative");
}
else{
System.out.println("Number is zero");
}
sc.close();
}
}

