import java.util.*;
public class CircularQueueUsingArray {
    public static void main(String[] args){

    }
}
class Queue
{
    int[] arr;
    int cap;
    int size;
    int front;
    // we can always get rear using this formula
    //rear=(front+size-1)%cap

    Queue(int cap){
        this.cap=cap;
        arr=new int[cap];
        size=0;
        front=0;
    }
    public void enqueue(int x){
        if(isFull()){
            return;
        }
        int rear=getRear();
        rear=(rear+1)%cap;
        arr[rear]=x;
        size++;
    }
    public int dequeue(){
        if(isEmpty()){
            return -1;
        }
        int val=arr[front];
        front=(front+1)%cap;
        size--;
        return val;
    }

    public int getFront(){
        if(isEmpty()){
            return -1;
        }
        return front;
    }
    public int getRear(){
        if(isEmpty()){
            return -1;
        }
        return (front+size-1)%cap;
    }
    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return (size==0);
    }
    public boolean isFull(){
        return (size==cap);
    }
}
