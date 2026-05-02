import java.util.*;
public class LinkedList{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Node head=null;
        head=Node.insertAtEnd(head, 30);
        head=Node.insertAtEnd(head, 20);
        head=Node.insertAtEnd(head, 10);

        head=Node.insertAtPosition(head, 25, 2) ;
        Node.printList(head); 
        System.out.println("20 found at index "+Node.searchInLinkedList(head,20) );
        head=Node.recReverseLinkedList(head);
        Node.printList(head);
        // head=Node.deleteAtEnd(head);
        //  Node.printList(head);
        // head=Node.deleteAtBegin(head);
        // head=Node.deleteAtBegin(head);
        // head=Node.deleteAtBegin(head);
        
       
    }
}
class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        next=null;
    }
    public static Node insertAtBegin(Node head,int data){
        Node temp=new Node(data);
        temp.next=head;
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
        return head;
    }
    public static Node insertAtPosition(Node head, int data, int pos){
        Node temp=new Node(data);
        if(pos==1){
            temp.next=head;
            return temp;
        }
        int ctr=1;
        Node curr=head;
        while(ctr<pos-1 && curr!=null){
            curr=curr.next;
            ctr++;
        }
        if(curr==null){
            return head;
        }
        temp.next=curr.next;
        curr.next=temp;
        return head;
    }
    public static Node deleteAtBegin(Node head){
        if(head==null){
            return null;
        }
        return head.next;
        
    }
    public static Node deleteAtEnd(Node head){
        if(head==null || head.next==null){
            return null;
        }
        Node curr=head;
      
        while(curr.next.next!=null){
            
            curr=curr.next;
        }
        curr.next=null;
        return head;

    }
    public static void printList(Node head){
        Node curr=head;
        while(curr!=null){
            System.out.println(curr.data+" ");
            curr=curr.next;
        }
        
    }
    //recursive function to print singly linked list
    public static void recprintList(Node head){
        if(head==null){
            return;
        }
        System.out.println(head.data+" ");
        recprintList(head.next);
    }
    public static int searchInLinkedList(Node head,int data){
        Node curr=head;
        int pos=1;
        while(head!=null){
            if(curr.data==data){
                return pos;
            }
            else{
                pos++;
                curr=curr.next;
            }
        }
        return -1;
    }

    //iterative solution
    public static Node reverseLinkedList(Node head){
        
        Node curr=head;
        Node prev=null;
        while(curr!=null){
            Node next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }

    //recursive solution
    //first reversing the last n-1 nodes and then reversing the first node
    public static Node recReverseLinkedList(Node head){
        if(head==null|| head.next==null){
            return head;
        }
        Node rev_head=recReverseLinkedList(head.next);
        Node rev_tail=head.next;
        rev_tail.next=head;
        head.next=null;
        return rev_head;
    }

    //recursive solution 2
    //first reversing the start nodes and then reversing the last nodes
    //similar to our iterative solution
    public static Node recReverseLinkedList2(Node curr,Node prev){
        if(curr==null){
            return prev;
        }
        Node next=curr.next;
        curr.next=prev;
        return recReverseLinkedList2(next, curr);
    }

    //to remove duplicates
    public static void removeDuplicates(Node head){
        Node curr=head;
        while(curr!=null && curr.next!=null){
            if(curr.data==curr.next.data){
                curr.next=curr.next.next;
            }
            else{
                curr=curr.next;
            }
        }
    }

    //to get the middle element of linked list
    public static void printMiddleOfLinkedList(Node head){
        if(head==null){
            return;
        }
        Node slow=head;
        Node fast=head;
        while(fast!=null || fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        System.out.println(" middle node data = "+slow.data);
    }

    public static void printNthNodeFromLast(Node head,int n){
        Node first=head;
        int ctr=1;
        while(ctr<=n){
            if(first==null){
                return;
            }
            first=first.next;
        }
        Node second=head;
        while(first!=null){
            first=first.next;
            second=second.next;
        }
        System.out.println(" Nth node from last = "+second.data);

    }

    //if the list is sorted it inserts the new node at its correct position
    public static Node insertInSortedList(Node head,int data){
        Node temp=new Node(data);
        if(head==null){
            return temp;
        }
        if(head.data>data){
            temp.next=head;
            return temp;
        }
        Node curr=head;
        while(curr.next!=null && curr.next.data<data){
            curr=curr.next;
        }
        temp.next=curr.next;
        curr.next=temp;
        return head;
        
    }

    //recursive solution for reverising in grps of k
    public static Node reverseInGrpOfKNode(Node head,int k){
        Node curr=head;
        Node prev=null;
        int ctr=0;
        Node next=null;
        while(curr!=null && ctr<k){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
            ctr++;
        }
        if(next!=null){
            Node rev_head=reverseInGrpOfKNode(next,k);
            head.next=rev_head;
        }
        return prev;
    }

    //iterative solution to reverse in groups of k
    public static Node reverseInGrpOfKNode2(Node head, int k){
        Node curr=head;
        Node prev=null;
        Node prevFirst=null;
        boolean isFirst=true;
        while(curr!=null){
            Node first=curr;
            int count=0;
            while(curr!=null && count<k){
                Node next=curr.next;
                curr.next=prev;
                prev=curr;
                curr=next;
            }
            if(isFirst){
                head=prev;
                isFirst=false;
            }
            else{
                prevFirst.next=prev;
            }
            prevFirst=first;
        }
        return head;
    }

    //floyd's cycle detection
    public static boolean detectCycle(Node head){
        Node fast=head;
        Node slow=head;
        while(fast!=null || fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;
    }

    public static void detectAndRemoveLoop(Node head){
        Node fast=head;
        Node slow=head;
        while(fast!=null || fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                break;
            }
        }
        if(slow!=fast){
            return;
        }
        slow=head;
        while(slow.next!=fast.next){
            slow=slow.next;
            fast=fast.next;
        }
        fast.next=null;
    }

    public static Node segregateOddAndEvenNode(Node head){
        Node odd_head=null;
        Node odd_end=null;
        Node even_head=null;
        Node even_end=null;
        Node curr=head;
        while(curr!=null){
            if(curr.data%2==0){
                if(even_head==null){
                    even_head=curr;
                    even_end=curr;
                }
                else{
                    even_end.next=curr;
                    even_end=even_end.next;
                }
            }
            else{
                if(odd_head==null){
                    odd_head=curr;
                    odd_end=curr;
                }
                else{
                    odd_end.next=curr;
                    odd_end=odd_end.next;
                }
            }
            curr=curr.next;
        }
        if(odd_head==null|| even_head==null){
            return head;
        }
        even_end.next=odd_head;
        odd_end.next=null;
        return even_head;
    }

    public static Node mergeTwoSortedLinkedList(Node h1, Node h2){
        if(h1==null){
            return h2;
        }
        if(h2==null){
            return h1;
        }
        Node a=h1;
        Node b=h2;
        Node head=null;
        Node tail=null;
        if(h1.data<=h2.data){
            head=tail=a;
            a=a.next;
        }
        else{
            head=tail=b;
            b=b.next;
        }
        while(a!=null && b!=null){
            if(a.data<=b.data){
                tail.next=a;
                a=a.next;
            }
            else{
                tail.next=b;
                b=b.next;
            }
            tail=tail.next;
        }
        if(a==null){
            tail.next=b;
        }
        else{
            tail.next=a;
        }
        return head;
    }

    public static boolean isPalindrome(Node head){
        if(head==null){
            return true;
        }
        Node slow=head;
        Node fast=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        //Node rev=reverseLinkedList(slow.next);
        Node curr=slow.next;
        Node prev=null;
        while(curr!=null){
            Node next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        slow.next=prev;
        // prev contains the pointer to the first node after middle
        Node rev=prev;
        Node start=head;
        while(rev!=null){
            if(start.data!=rev.data){
                return false;
            }
            rev=rev.next;
            start=start.next;
        }
        return true;
    }

};