
// Parent class
class Vehicle {

    void start() {
        System.out.println("Vehicle is starting");
    }
}

// 4. Create a parent class Vehicle and child classes Bike and Car to demonstrate inheritance


class Bike extends Vehicle {
void bikeDetails() {
System.out.println("Bike has two wheels");
}
}
class Car extends Vehicle {
void carDetails() {
System.out.println("Car has four wheels");
}
}
class RoadLines {
public static void main(String[] args) {
Bike b = new Bike();
b.start();
b.bikeDetails();
Car c = new Car();
c.start();
c.carDetails();
}
}
