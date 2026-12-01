// 7).Calculate the total and percentage of marks obtained in five subjects.

import java.util.Scanner;

 class Marks{
 public static void main(String[] args) {
        
Scanner sc = new Scanner(System.in);

System.out.print("Enter marks of subject 1: ");
int mark1 = sc.nextInt();
System.out.print("Enter marks of subject 2: ");
int mark2 = sc.nextInt();
System.out.print("Enter marks of subject 3: ");
int mark3 = sc.nextInt();
System.out.print("Enter marks of subject 4: ");
int mark4 = sc.nextInt();
System.out.print("Enter marks of subject 5: ");
int mark5 = sc.nextInt();

int total = mark1 + mark2 + mark3 + mark4 + mark5;
double percentage = (total / 500.0) * 100;

System.out.println("Total Marks = " + total);
System.out.println("Percentage = " + percentage + "%");

sc.close();
}
}