class Vehicle {
    String brand;

    void displayVehicleInfo() {
        System.out.println("Vehicle Details:");
        System.out.println("Brand: " + brand);
    }
}

class Bike extends Vehicle {
    int speed;

    void displayBikeInfo() {
        System.out.println("Speed: " + speed + " km/h");
    }
}

class SportsBike extends Bike {
    String model;

    void displayModelInfo() {
        System.out.println("Model: " + model);
    }
}