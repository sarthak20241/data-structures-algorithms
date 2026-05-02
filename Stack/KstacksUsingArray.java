import java.util.*;
public class KstacksUsingArray {
    public static void main(String[] args){

    }
}
class KStack{
    int[] arr;
    int cap;
    int k;
    int[] next;
    int[] top;
    int freetop=0;  //the current free index where the element can be stored
    KStack(int cap,int k){
        this.arr=new int[cap];
        this.cap=cap;
        this.k=k;
        this.top=new int[k];    //stores the index of the top of each k stacks initially all are -1
        for(int i=0;i<k;i++){
            top[i]=-1;
        }   
        this.next=new int[cap];   //if the slot is free then it stores the index of next free slot else it stores the next element of the stack stored at this index
        for(int i=0;i<cap-1;i++){
            next[i]=i+1;        //next free slot is the next index
        }
        next[cap-1]=-1; //there is no free slot next to the last element of the array
    }

    //sn -> stack number [0,k-1]
    public void push(int sn,int data){
        if(freetop==-1){
            System.out.println("Stack Overflow");
            return;
        }
        int i=freetop;
        freetop=next[i];    //allocating next free index to free top
        next[i]=top[sn];    //the last element index is stored at the current index of next so that when popping the top the next of i has the index to next element in the stack
        top[sn]=i;  //updating the new top of the current stack sn
        arr[i]=data;
        
    }

    public int pop(int sn){
        if(top[sn]==-1){
            System.out.println("UnderFlow");
            return -1;
        }
        int i=top[sn];
        top[sn]=next[i];    //assigning the new top as the next element in stack
        next[i]=freetop;    //now since the index is free so we will declare ith index as free and the next free slot will be current free top
        freetop=i;  // updating the free top as ith index
        return arr[i];
    }

    public boolean isEmpty(int sn){
        return (top[sn]==-1);
    }


}
