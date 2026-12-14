//6. Frequency Counting: Accept a sentence and use a HashMap to count the frequency of each character, ignoring spaces.

import java.util.HashMap;
import java.util.Scanner;
class Sentence{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter a sentence:");
String str=sc.nextLine();
HashMap<Character, Integer> map = new HashMap<>();
for(int i=0;i<str.length();i++){
char ch=str.charAt(i);
if(ch!=' '){
map.put(ch, map.getOrDefault(ch, 0)+1);
}
}
System.out.println("character Frequency:");
for(Character ch: map.keySet()){
System.out.println(ch + " = " + map.get(ch));
}
sc.close();
}
}