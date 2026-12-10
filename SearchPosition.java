// 7. Search for a given number in an array and display its position if found. using java program code

import java.util.Scanner;
class SearchPosition{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int arr[] = {10, 20, 30, 40, 50};
System.out.println("Enter a number to search:");
int search = sc.nextInt();
boolean found = false;
for(int i = 0; i < arr.length; i++){
if(arr[i] == search){
System.out.println("Number found at position: " + (i + 1));
found = true;
break;
}
}
if(!found){
System.out.println("Number not found in the array");
}
sc.close();
}
}
