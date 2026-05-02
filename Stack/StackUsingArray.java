import java.util.*;

public class StackUsingArray{
    public static void main(String[] args){

    }
}

class MyStack2{
    ArrayList<Integer> arr=new ArrayList<Integer>();
    int top;

    MyStack2(){
        top=-1;
    }

    public void push(int data){
        top++;
        arr.add(data);
    }
    public int pop(){
        if(top>=0)
        {   
            int res=arr.remove(top);
            top--;
            return res;
        }
        return -1;
    }

    public int peek(){
        if(top>=0)
        {   
            int res=arr.get(top);
            return res;
        }
        return -1;
    }

    public int size(){
        return arr.size();
    }

    public boolean isEmpty(){
        return arr.isEmpty();
    }
}

class MyStack{
    int[] arr;
    int maxsize;
    int top;

    MyStack(int size){
        this.arr=new int[size];
        this.maxsize=size;
        top=-1;
    }

    public void push(int data){
        if(top<maxsize){
            top++;
            arr[top]=data;
        }
        else{
            System.out.println("Overflow");
        }
    }

    public int pop(){
        if(top>=0){
            int val=arr[top];
            arr[top]=0;
            top--;
            return val;
        }
        System.out.println("Underflow");
        return -1;
    }

    public int peek(){
        if(top>=0){
            return arr[top];
        }
        System.out.println("Underflow");
        return -1;
    }

    public int size(){
        return this.top+1;
    }

    boolean isEmpty(){
        return (top==-1);
    }
}