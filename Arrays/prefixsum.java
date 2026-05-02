import java.util.*;

//to calculate the sum of array from index l to index r
//Using Prefix sum method
//Make another array which contains sum of all elements upto that index
//u can obtain sum of index l to r by
//sum= Ps[r]-Ps[l-1]
//if l==0 sum =Ps[r]
public class prefixsum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int l=sc.nextInt();
        int r=sc.nextInt();
        System.out.println("Sum from index "+l+" to "+r+" is = "+returnSum(arr,l,r));
    }
    static int[] prefixSum(int[] arr){
        int[] pr=new int[arr.length];
        pr[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            pr[i]=pr[i-1]+arr[i];
        }
        return pr;
    }
    static int returnSum(int[] arr,int l,int r){
        int[] pr=prefixSum(arr);
        if(l==0){
            return pr[r];
        }
        return pr[r]-pr[l-1];
    }
}
