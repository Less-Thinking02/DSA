//node

class LL{

Node head;
Node tail;
int size;

 LL() {
    this.size = 0;
}


void InsertAtFirst(int data) {

    Node newNode = new Node(data);
if(head==null){
head = newNode;
tail = newNode;
size++;
return;
}

newNode.next = head;
head = newNode;
size++;

}

 class Node {

    int data;
    Node next;
 

    public Node(int data) {
        this.data = data;
        this.next = null;
    }

    
 
}

}

public class Linkedlist{
     
     public static void main(String[] args) {
        LL linkedlist1 = new LL();

        linkedlist1.InsertAtFirst(10);
     }
}


