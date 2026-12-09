// 5. Create a Calculator class that demonstrates method overloading using different numbers and types of parameters

class Calculations{
int add(int a,int b){
return a+b;
}
int add(int a,int b,int c){
return a+b+c;
}
double add(double a,double b){
return a+b;
}
int multiply(int a,int b){
return a*b;
}
public static void main(String[] args){
Calculations obj = new Calculations();
System.out.println("Addition of two numbers: " + obj.add(10, 20));
System.out.println("Addition of three numbers: " + obj.add(10, 20, 30));
System.out.println("Addition of double numbers: " + obj.add(10.5,20.5));
System.out.println("Multiplication: " + obj.multiply(5, 4));
}
}