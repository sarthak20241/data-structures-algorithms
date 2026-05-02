import java.util.*;
public class CircularLinkedList {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Node tail=null;
    }
}
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        next=null;
    }

    public static void printList(Node head){
        if(head==null){
            return;
        }
        Node curr=head;
        do{
            System.out.println(curr.data+" ");
            curr=curr.next;
        }while(curr!=head);

    }

    public static Node insertAtBeginning(Node head, int data){
        Node temp=new Node(data);
        if(head==null){
            temp.next=temp;
            return temp;
        }
        temp.next=head;
        Node curr=head;
        while(curr.next!=head){
            curr=curr.next;
        }
        curr.next=temp;
        return temp;
    }
    //optimized solution O(1)
    public static Node insertAtBeginning2(Node head, int data){
        Node temp=new Node(data);
        if(head==null){
            temp.next=temp;
            return temp;
        }
        temp.next=head.next;
        head.next=temp;
        int tp=head.data;
        head.data=temp.data;
        temp.data=tp;
        return head;
    }
    //uses the tail pointer to add at the first index and returning the new head pointer
    //function maintains the tail pointer
    public static Node insertAtBeginning3(Node tail, int data){
        Node temp=new Node(data);
        if(tail==null){
            temp.next=temp;
            return temp;
        }
        temp.next=tail.next;
        tail.next=temp;
        
        return tail;
    }

    public static Node insertAtEnd(Node head,int data){
        Node temp=new Node(data);
        if(head==null){
            temp.next=temp;
            return temp;
        }
        Node curr=head;
        while(curr.next!=head){
            curr=curr.next;
        }
        curr.next=temp;
        temp.next=head;
        return head;
    }

    //utilizes the tail pointer to add at the end and updates the tail pointer by returning the updated tail pointer
    public static Node insertAtEnd2(Node tail, int data){
        Node temp=new Node(data);
        if(tail==null){
            temp.next=temp;
            return temp;
        }
        temp.next=tail.next;
        tail.next=temp;
        
        return temp;    //temp is the new tail
    }
    //utilizing and updating head
    // inserting after head and then swapping the data of head and the second element and returning the second element as head
    //O(1)
    public static Node insertAtEnd3(Node head,int data){
        Node temp=new Node(data);
        if(head==null){
            temp.next=temp;
            return temp;
        }
        temp.next=head.next;
        head.next=temp;
        int tp=head.data;
        head.data=temp.data;
        temp.data=tp;
        return temp; //temp is the new head
    }

    public static Node deleteAtBeginning(Node head){
        if(head==null|| head.next==head){
            return null;
        }
        Node curr=head;
        while(curr.next!=head){
            curr=curr.next;
        }
        curr.next=head.next;
        return curr.next;
    }

    //O(1)
    //copying the data of the second element to head and then simply deleting the second element
    public static Node deleteAtBeginning2(Node head){
        if(head==null|| head.next==head){
            return null;
        }
        
        head.data=head.next.data;
        head.next=head.next.next;
        return head;
    }
    //using tail in O(1)
    public static Node deleteAtBeginning3(Node tail){
        if(tail==null|| tail.next==tail){
            return null;
        }
        
        tail.next=tail.next.next;
        return tail;
    }

    public static Node deleteKthNode(Node head,int k){
        if(k==1){
            return deleteAtBeginning(head);
        }
        int ctr=1;
        Node curr=head;
        while(ctr<k-1){
            curr=curr.next;
        }
        curr.next=curr.next.next;
        return head;
    }
}