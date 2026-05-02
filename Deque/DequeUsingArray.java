import java.util.*;

public class DequeUsingArray{
    public static void main(String[] args){

    }
}
class Deque{
    int[] arr;
    int size;
    int front;
    int cap;

    Deque(int cap){
        this.cap=cap;
        size=0;
        front=0;
        arr=new int[cap];
    }

    public void insertFront(int data){
        if(isFull()){
            return;
        }
        front=(front-1+cap)%cap;
        arr[front]=data;
        size++;
    }

    public int deleteFront(){
        if(isEmpty()){
            return -1;
        }
        int val=arr[front];
        front=(front+1)%cap;
        size--;
        return val;
    }

    public void insertRear(int data){
        if(isFull()){
            return;
        }
        int rear=getRear();
        rear=(rear+1)%cap;
        arr[rear]=data;
        size++;
    }
    public int deleteRear(){
        if(isEmpty()){
            return -1;
        }
        int rear=getRear();
        int val=arr[rear];
        size--; //value of rear will be updated by updating size;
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
        int rear=(front+size-1)%cap;
        return rear;
    }
    public boolean isEmpty(){
        return (size==0);
    }
    public boolean isFull(){
        return (size==cap);
    }
}