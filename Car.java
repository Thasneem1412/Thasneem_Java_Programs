class Car {
    
    String make;
    String model;
    int year;

    // Constructor
    Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    // Method to display car details
    void display() {
        System.out.println("Year: " + year + ", Make: " + make + ", Model: " + model);
    }

    // Main method
    public static void main(String[] args) {
        // Hardcoded object creation
        Car obj1 = new Car("Toyota", "Corolla", 2021);
        obj1.display();

        Car obj2 = new Car("Ford", "Mustang", 1969);
        obj2.display();
         Car obj3 = new Car("Honda","Civic", 2023);
        obj3.display();
    }
}