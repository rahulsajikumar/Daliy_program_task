//5. Iterator: Create an ArrayList of integers and use an Iterator to remove all even numbers while traversing the collection.

import java.util.ArrayList;
import java.util.Iterator;
class RemovingElements{
public static void main(String[] args) {
ArrayList<Integer> numbers = new ArrayList<>();
numbers.add(10);
numbers.add(15);
numbers.add(20);
numbers.add(25);
numbers.add(30);
numbers.add(35);
Iterator<Integer> it = numbers.iterator();
while (it.hasNext()) {
int num = it.next();
if(num % 2 == 0){
it.remove();
}
}
System.out.println("After removing even numbers: " + numbers);
}
}
