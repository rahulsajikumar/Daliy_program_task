// 2. Create a Rectangle class with length and breadth. Add methods to calculate area and perimeter

class Rectangle{
int length;
int breadth;

Rectangle(int l,int b){
length=l;
breadth=b;
}
void calculateArea(){
int area= length * breadth;
System.out.println("Area of Rectangle: "+ area);
}
void calculatePerimeter(){
int perimeter= 2*(length + breadth);
System.out.println("Perimeter of Rectangle: "+ perimeter);
}
public static void main(String[] args){
Rectangle r= new Rectangle(10,5);
r.calculateArea();
r.calculatePerimeter();
}
}
