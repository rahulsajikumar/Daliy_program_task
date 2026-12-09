// 3. Create a Car class with a constructor to initialize brand, model and price. Display the car details


class Car {
 String brand;
 String model;
 double price;
 Car(String b, String m, double p) {
 brand = b;
 model = m;
 price = p;
 }
 void display() {
 System.out.println("Car Brand: " + brand);
 System.out.println("Car Model: " + model);
 System.out.println("Car Price: " + price);
 }
 public static void main(String[] args) {
 Car c1 = new Car("Toyota", "Innova", 1500000);
 Car c2 = new Car("Honda", "City", 1200000);
 Car c3 = new Car("Hyundai", "Creta", 1400000);
 c1.display();
 c2.display();
 c3.display();
 }
}
