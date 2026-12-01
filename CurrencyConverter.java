//10). Read an amount in Indian rupees and convert it into dollars using a user-provided exchange rate.

import java.util.Scanner;

class CurrencyConverter{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.print("Enter amount in Indian Rupees: ");
double rupees =sc.nextDouble();

System.out.print("Enter exchange rate :");
double exchangeRate = sc.nextDouble();
double dollars = rupees/exchangeRate;

System.out.println("Amount in Indian Rupees: Rs. " + rupees);
System.out.println("Amount in Us Dollars: $" + dollars);
sc.close();
}
}