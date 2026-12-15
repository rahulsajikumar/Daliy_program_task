// 3. Anagram Check: Write a program to check whether two strings are anagrams of each other. Example: listen and silent


import java.util.Arrays;
class AnagramCheck {
public static void main(String[] args) {
String str1 = "listen";
String str2 = "silent";
char[] a = str1.toCharArray();
char[] b = str2.toCharArray();
Arrays.sort(a);
Arrays.sort(b);
if(Arrays.equals(a, b)){
System.out.println("Strings are Anagrams");
}else{
System.out.println("Strings are not Anagrams");
}
}
}
