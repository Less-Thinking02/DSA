// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;

/*  Create a linked list with 4 nodes containing values 5, 10, 15, 20 and print their values.
Use a Node class with int data and Node next.*/

public class car {

    public static void main(String[] args) {
        
        NodePractice p1 = new NodePractice();
        NodePractice p2 = new NodePractice();
        NodePractice p3 = new NodePractice();
        NodePractice p4 = new NodePractice();

p1.data = 5;
p2.data = 10;
p3.data = 15;
p4.data = 20;

p1.next = p2;
p2.next = p3;
p3.next = p4;

NodePractice current = p1;
// NodePractice current = head;

while(current!=null){

System.out.println("\n"+current.data);

current = current.next;

}

    }


}


class NodePractice{

    int data;
    NodePractice next;
}