import java.util.*;
public class StackUsingLinkedList {
    public static void main(String[] args) throws Exception {}
}

class MyStack{
    Node head;
    int size;

    MyStack(){
        head=null;
        size=0;
    }
    public void push(int data){
        Node temp=new Node(data);
        temp.next=head;
        head=temp;
        size++;
    }
    public int pop(){
        if(head!=null){
            int data=head.data;
            head=head.next;
            size--;
            return data;    
        }
        return -1;
    }
    public int peek(){
        if(head!=null){
            return head.data;
        }
        return -1;
    }
    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return (head==null);
    }
}

class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }

}
