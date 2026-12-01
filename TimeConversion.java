//8).Read a number of seconds and convert it into hours, minutes and seconds

import java.util.Scanner;

class TimeConversion {
public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

System.out.print("Enter the number of seconds: ");
int totalSeconds = sc.nextInt();

int hours = totalSeconds / 3600;
int minutes = (totalSeconds % 3600) / 60;
int seconds = totalSeconds % 60;

System.out.println("Hours = " + hours);
System.out.println("Minutes = " + minutes);
System.out.println("Seconds = " + seconds);

sc.close();
}
}
