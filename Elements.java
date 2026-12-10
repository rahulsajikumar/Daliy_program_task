//2. LinkedList: Create a LinkedList of integers. Add elements at the beginning and end, remove the first and last elements, and display the final list.

import java.util.LinkedList;
class Elements{
public static void main(String[] args){
LinkedList<Integer> list = new LinkedList<>();
list.add(10);
list.add(20);
list.add(30);
System.out.println("Original List: " + list);
list.addFirst(5);
list.addLast(40);
System.out.println("after adding: " + list);
list.removeFirst();
System.out.println("Final list: " + list);
}
}
