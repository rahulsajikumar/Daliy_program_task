// 1. ArrayList: Store 10 student names in an ArrayList and display them in reverse order without using Collections.reverse().

import java.util.ArrayList;
import java.util.Scanner;
class ArrayReverse{
public static void main(String[] args){
Scanner sc =new Scanner(System.in);
ArrayList<String> names =new ArrayList<>();
System.out.println("Enter 10 students names:");
for(int i=0;i<10;i++){
names.add(sc.nextLine());
}
System.out.println("\nStudent names in reverse order:");
for(int i = names.size() -1;i>0;i--){
System.out.println(names.get(i));
}
sc.close();
}
}