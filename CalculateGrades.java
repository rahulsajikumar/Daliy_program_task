//6). Write a Java program to calculate grades based on marks (A, B, C, D, Fail).

import java.util.Scanner;

class CalculateGrades{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);
System.out.println("Enter your marks: ");
int marks = sc.nextInt();

if(marks>=90 && marks<=100){
System.out.println("Grade : A");
}
else if(marks>=80){
System.out.println("Grade : B");
}
else if(marks>=70){
System.out.println("Grade : C");
}
else if(marks>=60){
System.out.println("Grade : D");
}
else if(marks>=0 && marks<40){
System.out.println("Grade : Fail");
}
else{
System.out.println("Invalid marks");
}
sc.close();
}
}
