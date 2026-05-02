import java.util.*;
public class CycleSort {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        cycleSort(arr,n);
        System.out.println(Arrays.toString(arr));
    }
    //cycle sort when no duplicate elements
    public static void Dcyclesort(int[] arr,int n){
        for(int cs=0;cs<n-1;cs++){
            int pos=cs;
            int item=arr[cs];
            for(int i=cs+1;i<arr.length;i++){
                if(arr[i]<item){
                    pos++;
                }
            }

            int temp=arr[pos];
            arr[pos]=item;
            item=temp;

            while(pos!=cs){
                pos=cs;
                for(int i=cs+1;i<arr.length;i++){
                    if(arr[i]<item){
                        pos++;
                    }
                }

                temp=arr[pos];
                arr[pos]=item;
                item=temp;
            }
        }
    }
    public static void cycleSort(int[] arr,int n){
        //no. of memory writes
        int writes=0;
        for(int cs=0;cs<n-1;cs++){
            int pos=cs;
            int item=arr[cs];
            //finding number of elements lesser than the cycle start
            for(int i=cs+1;i<n;i++){
                if(arr[i]<item){
                    pos++;
                }
            }
            // If item is already in correct position
            if (pos == cs)
                continue;
            //handling the duplicate elements appending the element after rest of duplicate elements at current pos
            while(item==arr[pos]){
                pos++;
            }
            //if the element is already sorted then dont swap else swap
            if(pos!=cs){
                //swap
                int temp=arr[pos];
                arr[pos]=item;
                item=temp;
                writes++;
            }

            //sorting the cycle elements
            while(pos!=cs){
                pos=cs;
                //finding the correct position of current item in cycle
                for(int i=cs+1;i<n;i++){
                    if(arr[i]<item){
                        pos++;
                    }
                }
                //skipping duplicate elements
                while(item==arr[pos]){
                    pos++;
                }
                //swapping elements
                if(item!=arr[pos]){
                    //swap
                    int temp=arr[pos];
                    arr[pos]=item;
                    item=temp;
                    writes++;
                }
            }
        }

        System.out.println("Memory Writes = "+writes);
    }

    
}

