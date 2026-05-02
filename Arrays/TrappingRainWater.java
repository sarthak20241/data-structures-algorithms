import java.util.*;
public class TrappingRainWater {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(trappingRainWater(arr));
    }
    static int trappingRainWater(int[] arr){
        int n=arr.length;
        int[] l=new int[arr.length];
        int[] r=new int[arr.length];
        l[0]=arr[0];
        r[n-1]=arr[n-1];
        int res=0;
        //calculating lmax and rmax 
        for(int i=1;i<arr.length;i++){
            if(arr[i]>l[i-1]){
                l[i]=arr[i];
            }
            else{
                l[i]=l[i-1];
            }
        }
        for(int i=n-2;i>=0;i--){
            if(arr[i]>r[i+1]){
                r[i]=arr[i];
            }
            else{
                r[i]=r[i+1];
            }
        }
        //calculating result
        for(int i=1;i<=n-2;i++){
            res+=(int)Math.min(r[i],l[i])-arr[i];
        }
        return res;
    }
}


