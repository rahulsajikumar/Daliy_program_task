// 2.Create a method that accepts a number and returns its factorial.

import java.util.Scanner;

class Factorials{
public static long Factorial(int n){
long fact=1;
for(int i=1;i<=n;i++){
fact=fact*1;
}
return fact;
}
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.print("Enter a number: ");
int num=sc.nextInt();
if(num<0){
system.out.println("Factorial is not defined negative numbers ");
}else{
long result=long Factorial(num);
System.out.println("Factorial of " + num + " + " + result);
}
sc.close();
}
}

