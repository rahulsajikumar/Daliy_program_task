// 7. Word Frequency: Accept a sentence and find the frequency of each word using HashMap

import java.util.HashMap;
import java.util.Scanner;
class WordFreq{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter a sentence:");
String str=sc.nextLine();
String words[]=str.toLowerCase().split("\\s+");
HashMap<String, Integer> map=new HashMap<>();
for(int i=0;i<words.length;i++){
if(map.containsKey(words[i])){
map.put(words[i],map.get(words[i])+1);
}else{
map.put(words[i],1);
}
}
System.out.println("Word Frequency:");
for(String word:map.keySet()){
System.out.println(word +" =" + map.get(word));
}
sc.close();
}
}