// 3). Write a Java program to find the largest of three numbers

import java.util.Scanner;

class LargestNumber{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);

int a,b,c;
System.out.println("Enter three number");
a = sc.nextInt();
b = sc.nextInt();
c = sc.nextInt();
if(a>=b && a>=c){
 System.out.println(a + "is largest number");
}
else if(b>=a && b>=c){
System.out.println(b + "is largest number");
}
else{
System.out.println(c + "is largest number");
}
sc.close();
}
}