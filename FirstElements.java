// 7. Collection Comparison: Create two ArrayList objects containing numbers and identify the elements that are present in the first list but not in the second.

import java.util.ArrayList;
class FirstElements{
public static void main(String[] args){
ArrayList<Integer>list1 =new ArrayList<>();
ArrayList<Integer>list2 =new ArrayList<>();
list1.add(10);
list1.add(20);
list1.add(30);
list1.add(40);
list1.add(50);

list2.add(20);
list2.add(40);
list2.add(60);
ArrayList<Integer> result = new ArrayList<>();
for(int num : list1){
if(!list2.contains(num)){
result.add(num);
}
}
System.out.println("First list: " + list1);
System.out.println("Second list: " + list2);
System.out.println("Elements present only in First List: " + result);
}
}