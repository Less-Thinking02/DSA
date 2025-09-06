package common;

//Problem Statement: Vehicle Factory
//You are building a backend system for a ride-hailing app (like Uber/Ola).
//Depending on the user’s request from the frontend, you need to create the correct type of Vehicle.
//
//Requirements:

//Create an interface Vehicle with a method drive().
//Implement different vehicle types:
//Car → prints "Driving a Car".
//
//Bike → prints "Riding a Bike".
//
//Truck → prints "Driving a Truck".
//
//Create a Factory class VehicleFactory with a static method:
//
//Vehicle getVehicle(String vehicleType)
//
//
//If "car" → return new Car()
//
//If "bike" → return new Bike()
//
//If "truck" → return new Truck()
//
//Else return null
//
//In main(), simulate frontend requests and create vehicles using the factory, then call drive().


interface Vehicle{
    void drive();
}

class Car implements Vehicle{

@Override
    public void drive(){
        System.out.println("car");
    }


}


class Bike implements Vehicle{

    @Override
    public void drive(){
        System.out.println("bike");
    }


}

class Truck implements Vehicle{

    @Override
    public void drive(){
        System.out.println("truck");
    }


}





class VehicleFactory{
    Vehicle getVehicle(String vehicleType){
        if(vehicleType.equals("Bike"))
        return new Bike();
        else if (vehicleType.equals("Truck"))
            return new Truck();
        else
            return new Car();
    }
}

