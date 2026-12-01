//4. Write a Java program to calculate the sum of numbers from 1 to N.

import java.util.Scanner;
class SumNumbers{
public static void main(String[] args){
Scanner sc =new Scanner(System.in);
int n,sum=0;
System.out.print("Enter a number:");
n = sc.nextInt();
for(int i=1;i<=n;i++){
sum=sum+i;
}
System.out.println("Sum of numbers = " + sum);
sc.close();
}
}