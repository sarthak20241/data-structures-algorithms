import java.util.*;
public class minHeap{
    int[] arr;
    int size;
    int capacity;
    minHeap(int  c){
        this.arr=new int[c];
        this.size=0;
        this.capacity=c;
    }

    int parent(int i){
        return (i-1)/2;
    }
    int left(int i){
        return (2*i)+1;
    }
    int right(int i){
        return (2*i)+2;
    }
    public void insert(int x){
        if(size==capacity){
            return;
        }
        size++;
        arr[size-1]=x;
        for(int i=size-1;i!=0 && arr[parent(i)]>arr[i];){
            arr=swap(arr,parent(i),i);
            i=parent(i);
        }
    }
    public int[] swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        return arr;
    }

    public void minHeapify(int i){
        int lt=left(i);
        int rt=right(i);
        
        while(lt<size || rt<size){
            int smallest=i;
            if(lt<size && arr[lt]<arr[i]){
                smallest=lt;
            }
            if(rt<size && arr[rt]<arr[smallest]){
                smallest=rt;
            }
            if(smallest!=i){
                arr=swap(arr,smallest,i);
                i=smallest;
                lt=left(i);
                rt=right(i);
            }
            else{
                break;
            }
        }
    }

    public int extractMin(){
        if(size==0){
            return Integer.MAX_VALUE;
        }
        if(size==1){
            size--;
            return arr[0];
        }
        int min=arr[0];
        swap(arr,0,size-1);
        size--;
        minHeapify(0);
        return min;
    }

    public void decreaseKey(int i,int x){
        arr[i]=x;
        while(i!=0 && arr[parent(i)]>arr[i]){
            swap(arr,parent(i),i);
            i=parent(i);
        }
    }

    public void delete(int i){ 
        decreaseKey(i,Integer.MIN_VALUE);
        extractMin();
    }
}