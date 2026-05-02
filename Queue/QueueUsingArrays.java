import java.util.*;

public class QueueUsingArrays{
    public static void  main(String[] args){

    }
}

//Linear queue
// front is always at 0 index;
class Queue{
    int[] arr;
    int size;
    int cap;

    Queue(int cap){
        this.cap=cap;
        arr=new int[cap];
        size=0;
    }

    public void enqueue(int x){
        if(isFull()){
            return;
        }
        arr[size]=x;
        size++;
    }

    public int dequeue() {
        if(isEmpty()){
            return -1;
        }
        int val=arr[0];
        for(int i=0;i<size-1;i++){
            arr[i]=arr[i+1];
        }
        size--;
        return val;
    }

    public int size(){
        return size;
    }
    
    public int getFront(){
        if(isEmpty()){
            return -1;
        }
        return 0;
    }
    public int getRear(){
        if(isEmpty()){
            return -1;
        }
        return size-1;
    }

    public boolean isEmpty(){
        return (size==0);
    }
    public boolean isFull(){
        return (size==cap);
    }

}