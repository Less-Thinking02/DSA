package src.Observer1;

public class Main{

    public static void main(String[] args) {

User u1 = new User("Alex");
User u2 = new User("Sydney");

Channel c1 = new Channel("Life's Good");

c1.subscribe(u1);
c1.subscribe(u2);

        c1.UploadVideo( "Vlog 1");

    }}
