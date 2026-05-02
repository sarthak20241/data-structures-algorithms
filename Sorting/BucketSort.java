import java.util.*;
public class BucketSort {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //no. of buckets
        int k=sc.nextInt();
        int[] arr=new int[n];
        
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        
        bucketSort(arr,n,k);
        System.out.println(Arrays.toString(arr));
    }
    public static void bucketSort(int[] arr,int n,int k){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        ArrayList<ArrayList<Integer>> bkt=new ArrayList<ArrayList<Integer>>();
        int bktsize=(max+1)/k;
        for(int i=0;i<k;i++){
            bkt.add(new ArrayList<Integer>());
        }
        for(int i=0;i<n;i++){
            int bi=(k*arr[i])/(max+1);
            bkt.get(bi).add(arr[i]);
        }
        for(int bi=0;bi<k;bi++){
            Collections.sort(bkt.get(bi));
        }
        int index=0;
        for(int i=0;i<k;i++){
            for(int j=0;j<bkt.get(i).size();j++){
                arr[index]=bkt.get(i).get(j);
                index++;
            }
        }
    }
}
