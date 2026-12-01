// 7). Write a Java program to check whether a character is a vowel, consonant, digit or special character.

 import java.util.Scanner;
 class CharacterCheck {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 char ch;
 ch= sc.next().charAt(0);
 if(ch=='a' || ch=='e' ||ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U' )
 {
 System.out.println("its vowels");
 }
 else if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')){
 System.out.println("its Consonants");
 }
 else if(ch>='0' && ch<='9'){
 System.out.println("its Digits");
 }
 else{
 System.out.print("its special Character");
 } 
 sc.close();   
 }
 }
