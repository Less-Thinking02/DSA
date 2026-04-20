//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

ll l1 = new ll();
l1.insertatstart(10);
l1.printall();
        l1.insertatstart(20);
        l1.printall();
        l1.insertatstart(30);
        l1.printall();
l1.insertatstart(40);
l1.printall();
        l1.insertatstart(50);
        l1.printall();

//l1.rever
    }
}

class ll{

    private Node head=null;
    private Node tail=null;
    public int size=0;

   void insertatstart(int val){

       Node n1 = new Node(val);
       if(head==null){
           head=n1;
           tail=n1;
           size++;
           return;
       }

       n1.next=head;
       head.prev=n1;
       head=n1;
size++;
   }

   void insertatend(int val){
       Node n1 = new Node(val);
       if(head==null){
           head=n1;
           size++;
           return;
       }

       n1.prev=tail;
       tail.next=n1;
       tail=n1;
       size++;

   }

   void deleteatstart(){

       if(head==null){
           System.out.println("List is empty. nothing to delete");
           return;
       }

       if(head==tail){
           head=null;
           tail=null;
           size--;
           return;
       }

       head=head.next;
       head.prev=null;
       size--;
   }

    void deleteatend(){

        if(head==null){
            System.out.println("List is empty. nothing to delete");
            return;
        }

        if(head==tail){
            head=null;
            tail=null;
            size--;
            return;
        }

        tail=tail.prev;
        tail.next=null;
        size--;
    }

    void insertatindex(int index, int val){

       if(index<0 || index>size){
System.out.println("Trying to insert at invalid index");
return;
       }

       if(index==0){
        insertatstart(val);
       }

         else if(index==size){
          insertatend(val);
         }

            else{
            Node n1 = new Node(val);
           Node temp;
            if(index<=size/2){


                temp=head;
                for(int i=1;i<index;i++){
                temp=temp.next;
            }
                n1.prev=temp;
                n1.next=temp.next;
                temp.next=n1;
                n1.next.prev=n1;
                size++;

            }
         else{
             temp=tail;
             for(int i=size-1;i>index;i--){
                 tail=tail.prev;
             }
             n1.next=temp;
             n1.prev=temp.prev;
             temp.prev=n1;
n1.prev.next = n1;
size++;
            }


            }

    }

    void deleteatindex(int index){
       if(index<0 || index>=size){
           System.out.println("Trying to delete at invalid index");
           return;
       }

       if(index==0){
           deleteatstart();
       }

       else if(index==size-1){
           deleteatend();
       }

       else {


           Node temp;

          if(index<=size/2) {
              temp=head;
              for(int i=1;i<index;i++){
                  temp=temp.next;

              }

              temp.next=temp.next.next;
              temp.next.prev=temp;
              size--;
           }
           else{
               temp=tail;
                for(int i=size-2;i>index;i--){
                     temp=temp.prev;
                }
                temp.prev=temp.prev.prev;
                temp.prev.next=temp;
                size--;
           }

       }
    }

    void insertafterval(int val){

       if(head==null){
           System.out.println("list is empty");
           return;
       }

       Node temp;
       temp=head;



Node n1= new Node(val);
if(temp==tail){
    if(temp.val==val){
      insertatend(val);
        return;
    }
else {
    System.out.println("Value not found");
    return; }
}


  while(temp.val!=val){
            temp=temp.next;

            if(temp==null){
                System.out.println("Value not found");
                return;
            }
        }

        if(temp==tail){
                insertatend(val);
                return;
        }

n1.next=temp.next;
n1.prev=temp;
n1.next.prev=n1;
temp.next=n1;
size++;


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