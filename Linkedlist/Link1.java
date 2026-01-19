package Linkedlist;

public class Link1 {
    public static void main(String[] args) {
        LinkedListU<Integer> list = new LinkedListU<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.display();
        System.out.println("After Deletion");
        // list.delete();
        list.display();

    }

}

class Node {
    Object value;
    Node nextNode;

    public Node(Object value, Node nextNode) {
        this.value = value;
        this.nextNode = nextNode;
    }

}

class LinkedListU<T> {
    Node head;

    public LinkedListU() {
        this.head = null;
    }

    public void add(Object value) {
        Node newNode = new Node(value, null);
        if (head == null) {
            head = newNode;
        } else {
            newNode.nextNode = head;
            head = newNode;
        }
    }

    public void delete(){
        head=head.nextNode;
    }
    public void display(){
        Node n=head;
        while(n!=null){
            System.out.println((T)n.value);
            n=n.nextNode;
        }
    }

}