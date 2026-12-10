//3. HashSet: Accept 10 numbers from the user and store them in a HashSet. Display the unique numbers and explain why duplicates are not stored.

import java.util.HashSet;
import java.util.Scanner;
class Duplicate{
public static void main(String[] args){
Scanner sc =new Scanner(System.in);
HashSet<Integer> numbers =new HashSet<>();
System.out.println("Enter 10 numbers:");
for(int i=1;i<=10;i++){
int num=sc.nextInt();
numbers.add(num);
}
System.out.println("Unique numbers are:");
for(int num:numbers){
System.out.println(num);
}
sc.close();
}
}