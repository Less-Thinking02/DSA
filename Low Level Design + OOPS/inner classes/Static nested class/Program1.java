// Question: Car & EngineType (Static Nested Class)

// Create a class Car with:

// Field: model.

// Field: engineType (of type static nested class EngineType).

// Inside Car, create a static nested class EngineType with:

// Field: name.


// ✅ Use the same EngineType object for multiple Cars (instead of creating a new one each time).

// 👉 Expected Output:
// Car: Swift, Engine: Petrol
// Car: Baleno, Engine: Petrol
// Car: Fortuner, Engine: Diesel
// Car: Tesla Model 3, Engine: Electric

public class Program1{

    
    public static void main(String[] args) {
            // Using predefined constants
  
        
        // Creating new EngineType object from 
     Car.EngineType myEngine = new Car.EngineType("Hybrid");
        Car car1 = new Car("Swift", myEngine);
        Car car2 = new Car("Baleno", myEngine);

        // Displaying details of each car
        car1.showDetails();
        car2.showDetails();
        
        
       
        
    }

 

}

 class Car {

    private String model;
    private EngineType EngineType;

    Car(String model, EngineType EngineType) {
        this.model = model;
        this.EngineType = EngineType;
    }

    void showDetails() {
        System.out.println("Car: " + model + ", Engine: " + EngineType.name);
    } 


  static class EngineType {
   private String name;
 

     EngineType(String name) {
        this.name = name;
    
  }  
    
}}