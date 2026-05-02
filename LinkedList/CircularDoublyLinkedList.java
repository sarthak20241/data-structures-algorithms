import java.util.*;
public class CircularDoublyLinkedList {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
    }
}
class Node{
    int data;
    Node next;
    Node prev;
    Node(int data){
        this.data=data;
        next=null;
        prev=null;
    }

    public static Node insertAtBegin(Node head,int data){
        Node temp=new Node(data);
        if(head==null){
            temp.next=temp;
            temp.prev=temp;
            return temp;
        }
        temp.prev=head.prev;
        temp.next=head;
        head.prev.next=temp;
        head.prev=temp;
        return temp;
    }
    public static Node insertAtEnd(Node head,int data){
        Node temp=new Node(data);
        if(head==null){
            temp.next=temp;
            temp.prev=temp;
            return temp;
        }
        temp.prev=head.prev;
        temp.next=head;
        head.prev.next=temp;
        head.prev=temp;
        return head;
    }
}
