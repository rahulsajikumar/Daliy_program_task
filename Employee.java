// 1. Create an Employee class with employee ID, name and salary. Create three objects and display their details.

class Employee{
int empid;
String name;
double salary;

Employee(int id, String n, double s){
empid =id;
name =n;
salary =s;
}

void display(){
System.out.println("Employee ID: "  + empid);
System.out.println("Employee Name: " + name);
System.out.println("Employee Salary: " + salary);
}

public static void main(String[] args){
Employee e1 = new Employee(101,"David", 25000);
Employee e2 = new Employee(102,"Arjun", 30000);
Employee e3 = new Employee(103,"Anand", 35000);
e1.display();
e2.display();
e3.display();
}
}