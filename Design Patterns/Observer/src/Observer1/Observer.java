package src.Observer1;

import java.util.*;

interface Subscriber{
    void update(String channelName, String videoTitle);
}

class User implements Subscriber{

    String name;

    public User(String name){
        this.name = name;
    }

   public void update(String channelName, String videoTitle){
        System.out.println(name + " got notified: New video '" + videoTitle + "' uploaded on " + channelName);
    }
}

class Channel{
    List <Subscriber>subscribers = new ArrayList<>();
String channelName;

Channel(String name){
    this.channelName=name;
}

    void subscribe(Subscriber s){
        subscribers.add(s);
    }

    void unsubscribe(Subscriber s){
        subscribers.remove(s);
    }

    void UploadVideo(String videoTitle){
       System.out.println("Uploaded Video: " + videoTitle + " in channel " + channelName );
        notifysubscribers(channelName, videoTitle);
    }

    void notifysubscribers(String channelName, String videoTitle){
        for(Subscriber s : subscribers)
s.update(channelName, videoTitle);
    }

}