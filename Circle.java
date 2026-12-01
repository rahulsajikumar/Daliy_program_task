//5). Read the radius of a circle and calculate its area and circumference


import java.util.Scanner;
class Circle{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);

System.out.print("Enter the radius: ");
double radius = sc.nextDouble();
double area = Math.PI * radius * radius;
double circumference = 2 * Math.PI * radius;
System.out.println("Area of the circle = " + area);
System.out.println("Circumference of the circle = " + circumference);

sc.close();
}
}
