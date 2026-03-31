public class Demo{
    public static void main(String [] args){
        Car car = new FuelCar();
        car.start();
        car.accelerate();
        car.brake();

    }
}

abstract class Car{ //abstract class ka object nahi bana sakte hai
    void start(){
        System.out.println("Car started");
    }

    abstract void accelerate();

    abstract void brake();
}

class FuelCar extends Car{
    @Override // means hum par wali class ka brake aur accelerate use nahi kar rahe hai hum ne khud ka apna banaya hai
    //ye optional hai isse likhna 
    void accelerate(){
        System.out.println("Fuel car is accelerating");
    }

    @Override
    void brake(){
        System.out.println("Fuel car is accelerating");
    }

}

class ElectricCar extends Car{
    @Override
    void accelerate(){
        System.out.println("Electric car is accelerating");
    }

    @Override
    void brake(){
        System.out.println("Electric car is stopping");
    }
}