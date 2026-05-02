
public class heapSort
{
    //Function to build a Heap from array.
    int left(int i){
        return (2*i)+1;
    }
    int right(int i){
        return (2*i)+2;
    }
    int parent(int i){
        return (i-1)/2;
    }
    void buildHeap(int arr[], int n)
    {
        // Your code here
        
        for(int i=(n-2)/2;i>=0;i--){
            heapify(arr,n,i);
        }
    }
    void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        
    }
 
    //Heapify function to maintain heap property.
    void heapify(int arr[], int n, int i)
    {
        // Your code here
        int lt=left(i);
        int rt=right(i);
        while((lt<n || rt<n)){
            int max=i;
            
            if(lt<n && arr[lt]>arr[i]){
                max=lt;
            }
            if(rt<n && arr[rt]>arr[max]){
                max=rt;
            }
            if(max!=i){
                swap(arr,i,max);
                i=max;
                lt=left(i);
                rt=right(i);
            }
            else{
                break;
            }
        }
        
    }
    
    //Function to sort an array using Heap Sort.
    public void heapSort(int arr[], int n)
    {
        //code here
        buildHeap(arr,n);
        for(int i=n-1;i!=0;i--){
            swap(arr,0,i);
            heapify(arr,i,0);
        }
        
       
        
    }
 }