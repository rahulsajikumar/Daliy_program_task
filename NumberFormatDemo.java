// 8. Write a program to handle NumberFormatException when converting a string into an integer.

class NumberFormatDemo {
public static void main(String[] args) {
String str = "123";
try{
int num = Integer.parseInt(str);
System.out.println("Converted integer: " + num);
}
catch(NumberFormatException e) {
System.out.println("Invalid number format!");
}
System.out.println("Program continues...");
}
}
