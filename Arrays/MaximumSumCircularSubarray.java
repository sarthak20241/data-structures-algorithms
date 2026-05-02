import java.util.*;
public class MaximumSumCircularSubarray{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println(MaxSumCircularSubarray(arr));
    }

    //my attempt-- this is not the most efficient implementation
    static int maximumSumCircularSubarray(int[] arr){
        int max=arr[0];
        int sum=arr[0];
        int pole=0;
        int cirsum=0;
        for(int i=1;i<2*(arr.length)-1; i++){
            if(i>arr.length-1){
                //System.out.println("hi");
                boolean polechange=false;
                if(i-arr.length==pole)
                {   //sum-=arr[pole];
                    //System.out.println("circle sum"+cirsum);
                    sum-=(cirsum+arr[pole]);
                    pole++;
                    cirsum=0;
                    i=arr.length-1;
                    // System.out.println("sum at index "+(i-arr.length)+" "+sum);
                    // System.out.println("max at index "+(i-arr.length)+" "+max);
                    // System.out.println("pole "+pole);
                    polechange=true;
                }
                
                if(!polechange && sum+arr[i-arr.length]<arr[i-arr.length]){
                    
                    //System.out.println("circle sum"+cirsum);
                    sum-=(cirsum+arr[pole]);
                    pole++;
                    cirsum=0;
                    i=arr.length-1;
                    // System.out.println("sum at index "+(i-arr.length)+" "+sum);
                    // System.out.println("max at index "+(i-arr.length)+" "+max);
                    // System.out.println("pole "+pole);
                    polechange=true;
                }
                if(pole==arr.length){
                    break;
                }
                else if(!polechange){
                    sum=(int)Math.max(sum+arr[i-arr.length],arr[i-arr.length]);
                    //System.out.println("sum at index "+(i-arr.length)+" "+sum);
                    max=(int)Math.max(sum,max);
                    // System.out.println("max at index "+(i-arr.length)+" "+max);
                    // System.out.println("pole "+pole);
                    cirsum+=arr[i-arr.length];
                    
                }

                
            }
            
            else{
                if(sum+arr[i]<arr[i]){
                    sum=arr[i];
                    pole=i;
                }
                else{
                    sum+=arr[i];
                }
                max=(int)Math.max(sum,max);
                // System.out.println("sum and max at index "+i+" "+sum+" "+max);
                // System.out.println("pole "+pole);

            }
            
            
        }
        return max;
        
    }

    // maximum sum optimal solution gfg
    //get the maximum sum of any circular subarray
    // get the maximum sum of normal array elements
    // find the max of max sum of normal and circular subarray and that will be your answer
    // to find maximum sum of any circular subarray we need to find minimum sum normal array and subtract it with the sum of all elements of array
    static int MaxSumCircularSubarray(int[] arr){
        // calculating maximum sum of any circular subarray
        int n=arr.length;
        int min=arr[0];
        int sum=arr[0];
        int arrsum=arr[0];
        for(int i=1; i<n; i++){
            //sum+=arr[i];
            sum=(int)Math.min(sum+arr[i],arr[i]);
            min=(int)Math.min(min,sum); //minimum sum sub array
            arrsum+=arr[i];
        }
        int maxcirc=arrsum-min; //max sum of any circular subarray


        //calculating maximum sum of normal subarray
        sum=arr[0];
        int max=arr[0];
        for(int i=1;i<n;i++){
            sum=(int)Math.max(sum+arr[i],arr[i]);
            max=(int)Math.max(max,sum);
        }
        int maxnorm=max;    //maximum sum of normal subarray
        // System.out.println("maxcirc"+maxcirc);
        // System.out.println("maxnorm"+maxnorm);
        return (int)Math.max(maxcirc,maxnorm);  //returning the maximum of maximum sum of any circular subarray and normal subarray
    }
}