import java.util.*;
public class medianTwoSortedArrays {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int[] arr1=new int[n1];
        for(int i=0;i<n1;i++){
            arr1[i]=sc.nextInt();
        }
        int n2=sc.nextInt();
        int[] arr2=new int[n2];
        for(int i=0;i<n2;i++){
            arr2[i]=sc.nextInt();
        }

        System.out.println("Median of two arrays = "+medianOfTwoSortedArrays(arr1, arr2));
    }
    public static double medianOfTwoSortedArrays(int[] a1,int[] a2){
        int beg=0;
        int end=a1.length;
        int n1=a1.length;
        int n2=a2.length;
        while(beg<=end)
        {
            int i1=(beg+end)/2;
            int i2=((n1+n2+1)/2)-i1;
            
            int min1=(i1==n1)?Integer.MAX_VALUE:a1[i1];
            int min2=(i2==n2)?Integer.MAX_VALUE:a2[i2];

            int max1=(i1==0)?Integer.MIN_VALUE:a1[i1-1];
            int max2=(i2==0)?Integer.MIN_VALUE:a2[i2-1];

            if(max2<=min1 && max1<=min2){
                if((n1+n2)%2==0){
                    return (double)((Math.max(max1,max2)+Math.min(min1,min2))/2);
                }
                else{
                    return (double)Math.max(max1,max2);
                }
            }
            else if(max2>min1){
                beg=i1+1;
            }
            else{
                end=i1-1;
            }
            
        }
       return -1;
    }
}

