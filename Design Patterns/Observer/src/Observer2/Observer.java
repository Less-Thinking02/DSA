package src.Observer2;

import java.time.format.DateTimeFormatter;
import java.util.*;
import java.time.*;

public class Observer {
}

interface ObserverDevice
{
void Display(Double temp);
String getName();
}

class PhoneDisplay implements ObserverDevice{

    String name;

    PhoneDisplay(String name){
     this.name=name;
    }

    public String getName(){
        return name;
    }






    public void Display(Double temp){
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = now.format(formatter);


        System.out.println("Temperature at " + formattedDateTime + " in Phone" +name + "display is " + temp);
    }
}

class TVDisplay implements ObserverDevice{
String name;
    TVDisplay(String name){
        this.name=name;
    }



    public String getName(){
        return name;
    }

    public void Display(Double temp){

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String formattedDateTime = now.format(formatter);
        System.out.println("Temperature at " + formattedDateTime + " in TV+" + name + "+display is " + temp);
    }
}

class WeatherStation {

    List<ObserverDevice> weatherReportSubscriber = new ArrayList<>();

    void add(ObserverDevice o){
        weatherReportSubscriber.add(o);
        System.out.println(o.getName()  + "subscribed"); // this is giving error
    }

    void remove(ObserverDevice o){
        weatherReportSubscriber.remove(o);
    }

   void setTemp(Double temp){
        System.out.println("Temperature is updated to " + temp + " C" );
        notifySubscribers(temp);
    }

    void notifySubscribers(Double temp){
       for(ObserverDevice w : weatherReportSubscriber){
           w.Display(temp);
       }
    }


}