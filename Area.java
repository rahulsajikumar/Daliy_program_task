//4). Read the length and breadth of a rectangle and calculate its area and perimeter.

import java.util.Scanner;

class Area{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);


System.out.println("Enter length");
int length = sc.nextInt();


System.out.println("Enter breadth");
int breadth =sc.nextInt();


int area = length * breadth;
int perimeter = 2*(length + breadth);

System.out.println("Area of Rectangle :" +area);
System.out.println("Area of perimeter :" + perimeter);

sc.close();
}
}