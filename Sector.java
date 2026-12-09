// 6. Create a Shape parent class with a draw() method. Override it in Circle and Rectangle classes.

class Shape{
void draw(){
System.out.println("Drawing a shape");
}
}
class Circle extends Shape{
void draw(){
System.out.println("Drawing a Circle");
}
}
class Rectangle extends Shape{
void draw(){
System.out.println("Drawing a Rectangle");
}
}

class Sector{
public static void main(String[] args){
Shape s = new Circle();
s.draw();
s = new Rectangle();
s.draw();
}
}  