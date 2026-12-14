// 9. Stack: Implement a simple browser history using Stack. Allow the user to visit a page, go back to the previous page and display the current page.

import java.util.Stack;
import java.util.Scanner;
class Sorts{
public static void main(String[] args){
Stack<String> history =new Stack<>();
Scanner sc=new Scanner(System.in);
while(true){
System.out.println("\n1. Visit Page");
System.out.println("2. Go Back");
System.out.println("3. Display Cureent Page");
System.out.println("4. Exit");
System.out.println("Enter your choice: ");
int choice=sc.nextInt();
sc.nextLine();
switch(choice){
      case 1:
             System.out.print("Enter website name : ");
             String page=sc.nextLine();
             history.push(page);
             System.out.println("Page visited: " + page);
             break;

       case 2:
             if(history.size()>1){
             history.pop();
             System.out.println("back to previous page");
             }else{
             System.out.println("no previous page available");
             }
             break;

       case 3:
             if(!history.isEmpty()){
             System.out.println("Current Page: " + history.peek());
             }else{
             System.out.println("no page visited.");
             }
             break;
       case 4:
             System.out.println("Exiting browser...");
             sc.close();
             return;

      default: 
             System.out.println("Invalid choice");
             }
             }
             }
}
