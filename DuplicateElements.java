//6. Duplicate Elements: Write a program to find all duplicate elements in an integer array using HashSet.

import java.util.HashSet;
class DuplicateElements{
public static void main(String[] args){
int arr[]={10,20,30,20,40,10,50};
HashSet<Integer>set=new HashSet<>();
HashSet<Integer>duplicate=new HashSet<>();
for(int i=0;i<arr.length;i++){
if(!set.add(arr[i])){
duplicate.add(arr[i]);
}
}
System.out.println("Duplicate Elements:");
if(duplicate.isEmpty()){
System.out.println("No duplicate elements found");
}else{
for(int num:duplicate){
System.out.println(num);
}
}
}
}