//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

ll l1 = new ll();
l1.insertatstart(10);
l1.printall();
        l1.insertatstart(20);
        l1.printall();
    }
}

class ll{

    private Node head=null;
    private Node tail=null;

   void insertatstart(int val){

       Node n1 = new Node(val);
       if(head==null){
           head=n1;
           return;
       }

       n1.next=head;
       head.prev=n1;
       head=n1;

   }


   void printall(){

       Node temp;
       temp=head;

       while(temp!=null){
           System.out.print(temp.val + "-->");
           temp=temp.next;

       }
System.out.println("null");
   }

}

class Node{

     Node next=null;
     Node prev=null;
     int val;

    Node(int val){
        this.val=val;
    }

}