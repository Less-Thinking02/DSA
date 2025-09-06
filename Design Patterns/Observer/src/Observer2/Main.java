//Coding Question: Weather Station & Display Devices
//👉 Scenario
//A WeatherStation (Subject) collects temperature data.
//Different Displays (Observers) like PhoneDisplay and TVDisplay want to be notified whenever the temperature changes.
//Requirements:
//Create a WeatherStation class that keeps track of the current temperature.
//Observers (PhoneDisplay, TVDisplay) must implement an interface DisplayObserver.
//Whenever the temperature changes (via setTemperature()), all observers should get notified and display the updated temperature.
//Allow adding/removing observers dynamically.

package src.Observer2;

public class Main {
    public static void main(String[] args) {

        WeatherStation w1 = new WeatherStation();
        PhoneDisplay P1 = new PhoneDisplay("LG 101");
        TVDisplay t1 = new TVDisplay("Sony bravia");

        w1.add(P1);
        w1.add(t1);

        w1.setTemp(30.0);

        w1.remove(t1);
        w1.setTemp(40.0);

    }
}

