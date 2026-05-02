import java.util.*;
public class DoublyLinkedList {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Node head=null;
        head=Node.insertAtEnd(head, 20);
        head=Node.insertAtEnd(head,30);
        head=Node.insertAtEnd(head,40);
        
        Node.printList(head);
        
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
            return temp;
        }
        temp.next=head;
        head.prev=temp;
        return temp;
    }
    public static Node insertAtEnd(Node head,int data){
        Node temp=new Node(data);
        if(head==null){
            return temp;
        }
        Node curr=head;
        while(curr.next!=null){
            curr=curr.next;
        }
        curr.next=temp;
        temp.prev=curr;
        return head;
    }
    public static Node reverseList(Node head){
        if(head==null || head.next==null){
            return head;
        }
        Node curr=head;
        Node prev=null;
        while(curr!=null){
            //swapping the next and prev pointers
            prev=curr.prev;
            curr.prev=curr.next;
            curr.next=prev;
            curr=curr.prev;
        }
        //prev will contain the second element of final final list or the second last of original since .prev is swapped with .next therefore prev.prev will point to the first node
        return prev.prev;
    }
    public static void printList(Node head){
        Node curr=head;
        
        while(curr!=null){
            System.out.println(curr.data+" ");
            curr=curr.next;
        }
    }
    public static Node deleteAtBeginning(Node head){
        if(head==null || head.next==null){
            return null;
        }
        head=head.next;
        head.prev=null;
        return head;
    }
    public static Node deleteAtEnd(Node head){
        if(head==null || head.next==null){
            return null;
        }
        Node curr=head;
        while(curr.next!=null){
            curr=curr.next;
        }
        curr.prev.next=null;
        return head;
    }
}

