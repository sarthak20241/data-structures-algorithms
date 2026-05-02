import java.util.*;
public class QueueUsingLinkedList {
    public static void main(String[] args){

    }
}
class Queue{
    Node front;
    Node rear;
    int size;
    
    Queue(){
        front=null;
        rear=null;
        size=0;
    }

    public void enqueue(int data){
        Node temp=new Node(data);
        if(front==null){
            rear=temp;
            front=temp;
            size++;
            return;
        }
        rear.next=temp;
        rear=temp;
        size++;

    }
    
    public int dequeue(){
        if(front==null){
            return -1;
        }
        int val=front.data;
        front=front.next;
        if(front==null){
            rear=null;
        }
        size--;
        return val;
    }


    public boolean isEmpty(){
        return size==0;
    }
}

class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        next=null;
    }
}
