
public class Main {
    public static void main(String[] args) {

        Linkedlist ll = new Linkedlist();
        ll.insertatstart(40);
        ll.insertatstart(30);
        ll.insertatstart(20);
        ll.insertatstart(10);

        ll.printAll();
ll.inserusingrecusrion( 99 ,2);
        ll.printAll();


    }
}

class Linkedlist {
    int size = 0;
    Node head = null;
    Node tail = null;


    void insertatstart(int val) {
        Node node = new Node(val);

        if (head == null) {
            head = node;
            tail = node;
            size++;
            return;
        }

        node.next = head;
        head = node;

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }
        tail = temp;
        size++;
    }

    void insertatend(int val) {
        Node node = new Node(val);

        if (head == null) {
            head = node;
            tail = node;
            size++;
            return;
        }

        tail.next = node;
        tail = node;
        size++;
    }

    void insertatindex(int index, int val) {

        // insertatinvalidindex
        if (index < 0 || index > size) {

            return;
        }

        if (index == 0) {
            insertatstart(val);
            return;
        }

        if (index == size) {
            insertatend(val);
            return;
        }

        System.out.println(size + "here");
        Node n1 = new Node(val);
        Node temp = null;
        temp = head;

        for (int i = 1; i < index; i++) {

            temp = temp.next;
        }

        System.out.println(temp.value);
        n1.next = temp.next;
        temp.next = n1;

    }

    int deleteatstart() {
        if (head == null) {
            System.out.println("List is empty");
            return -1;
        }


        int val= head.value;
        if (size == 1) {

            head = null;
            tail = null;
            size--;
return val;
        }

        head = head.next;
        size--;

        return val;
    }

    int deleteatlast() {
        if (head == null) {
            System.out.println("List is empty");
            return -1;
        }

        int val=tail.value;
        if (size == 1) {
            head = null;
            tail = null;
            size--;
return val;
        }

        Node temp;
        temp = head;
        for (int i = 1; i < size - 1; i++) {
            temp = temp.next;
        }

        tail = temp;
        temp.next = null;
size--;
        return val;
    }

    int deleteatindex(int index) {


        if (index <= -1 || index >= size) {
            System.out.println("Index out of range");
            return -1;
        }

        if (index == 0) {
            deleteatstart();
        }

        if (index == size - 1) {
            deleteatlast();
        }


        Node temp;
        temp = head;
        for (int i = 1; i < index; i++) {
            temp = temp.next;
        }
int val = temp.next.value;
        temp.next = temp.next.next;
size--;
return val;
    }

    void inserusingrecusrion(int val, int position) {
        head = insertusingrecursion( head, val , position);
    }

 private   Node insertusingrecursion(Node head, int val,int position) {

        if(position<0 || position>size){
            System.out.println("Invalid position");
            return head;
        }


        if(head==null){
            Node n1 = new Node(val);
            tail=n1;
            size++;
            return n1;
        }

        if(position==0){
Node n1 = new Node(val);
n1.next= head;
size++;
return n1;
        }
//
        head.next = insertusingrecursion(head.next, val ,position-1);

        return head;

    }

    void printAll() {
        System.out.println("wow");
        Node temp = head;
        while (temp != null) {   // Loop through until temp is null
            System.out.print(temp.value + "-->");  // Print the current node's value

            temp = temp.next;  // Move to the next node
        }
        System.out.println("null");  // Print the current node's value
        System.out.println(size);

    }

    class Node {
        int value;
        Node next;

        // Constructor for Node
        Node(int val) {
            value = val;
            next = null;
        }

    }

}