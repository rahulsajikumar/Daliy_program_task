// 4. HashMap: Store five country names and their capitals using a HashMap. Allow the user to enter a country name and display its capital.

import java.util.HashMap;
import java.util.Scanner;
class CountryName{
public static void main(String[] args){
Scanner sc =new Scanner(System.in);
HashMap<String, String> countries = new HashMap<>();
countries.put("India", "New Delhi");
countries.put("USA", "Washington DC");
countries.put("Japan", "Tokyo");
countries.put("France", "Paris");
countries.put("Germany", "Berlin");
System.out.println("Enter country name:");
String country = sc.nextLine();
if(countries.containsKey(country)){
System.out.println("Capital of " + country " is " + countries.get(country));
}else{
System.out.println("Country not found!");
}
sc.close();
}
}