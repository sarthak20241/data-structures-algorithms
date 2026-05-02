import java.util.*;
public class TwoStackInSingleArray {
    public static void main(String[] args) {
        
    }
}

class TwoStacks{
    int[] arr;
    int cap;
    int top1;
    int top2;
    TwoStacks(int cap){
        this.arr=new int[cap];
        this.cap=cap;
        top1=-1;
        top2=cap;
    }

    boolean push1(int x){
        if(top1<top2-1){
            top1++;
            arr[top1]=x;
            return true;
        }
        return false;
    }
     boolean push2(int x){
        if(top2>top1+1){
            top2--;
            arr[top2]=x;
            return true;
        }
        return false;
    }
    int pop1(){
        if(top1>=0){
            return arr[top1--];
        }
        return -1;
    }
    int pop2(){
         if(top2<cap){
            return arr[top2++];
        }
        return -1;
    }
    int peek1(){
        if(top1>=0){
            return arr[top1];
        }
        return -1;
    }
    int peek2(){
         if(top2<cap){
            return arr[top2];
        }
        return -1;
    }

    int size1(){
        return top1+1;
    }
    int size2(){
        return cap-top2;
    }
    boolean isEmpty1(){
        return (top1==-1);
    }
    boolean isEmpty2(){
        return (top2==cap);
    }

}
