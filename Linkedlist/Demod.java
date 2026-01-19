package Linkedlist;

public class Demod {
    public static void main(String[] args) {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.display();
        System.out.println("After Deletion");
        list.delete();
        list.display();

    
    }
}


class Node<T>{
    Object value;
    Node nextNode;
    Node prevNode;
    public Node(Object value, Node nextNode, Node prevNode){
        this.value=value;
        this.nextNode=nextNode;
        this.prevNode=prevNode;
    }

}

class DoublyLinkedList<T>{
    Node head;
    Node tail;

    public DoublyLinkedList(){
        this.head=null;
        this.tail=null;
    }
    public void add (Object value){
        Node newNode = new Node(value,null,null);
        if(head==null){
            head=newNode;
            tail=newNode;
        }else{
            tail.nextNode=newNode;
            newNode.prevNode=tail;
            tail=newNode;
        }

    }
    public void delete(){
        if(head==null){
            return;
        }else{
            head=head.nextNode;
            head.prevNode=null;
        }
    }
    public void display(){
        Node n=head;
        while(n!=null){
            System.out.println((T)n.value);
            n=n.nextNode;
        }
    }
}
