public class Demo2 {
    public static void main(String[] args){
        Car car = new ElectricCar();
        car.start();
        car.accelerate();
        car.brake();
    }
}

interface Car{
    void start(); 
    void accelerate();
    void brake();
}

class FuelCar implements Car{

    public void start(){
        System.out.println("Fuel car has started"); 
    }

    public void accelerate(){
        System.out.println("Fuel car is accelerating");
    }

    public void brake(){
        System.out.println("Fuel car is Stopping");
    }
}

class ElectricCar implements Car{

    public void start(){
        System.out.println("Electric car has Started");
    }

    public void accelerate(){
        System.out.println("Electric car is accelerating");
    }

    public void brake(){
        System.out.println("Electric car is stopping");
    }
}
