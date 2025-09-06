

package common;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        VehicleFactory v1 = new VehicleFactory();
        Vehicle vehicle = v1.getVehicle("Bike");
        vehicle.drive();
    }
}
