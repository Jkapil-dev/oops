//5	Create a class hierarchy for Vehicle → Car, Bike, where each subclass overrides a move() method.

        package questions;

public class Vehicle {
    public void move(){
        System.out.println("Vehicle is moving!");
    }

    public static void main(String[] args){

        Bike newBike = new Bike();
        newBike.move();

        Car newCar = new Car();
        newCar.move();
    }
}
class Bike extends Vehicle{
    @Override
    public void move(){
        System.out.println("Bike is moving!");
    }
}
class Car extends Vehicle{
    @Override
    public void move(){
        System.out.println("Car is moving!");
    }
}
