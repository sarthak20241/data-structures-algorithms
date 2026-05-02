import java.util.*;
public class repeatingElements {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        //int rep=findRepeatingElements(arr);
        int rep2=myAttempt(arr);
        //System.out.println("through gfg method = "+rep+" & my method = "+rep2);
        int vrep=findRepeatingElement2(arr);
        System.out.println("in variant version = "+vrep+" & my method = "+rep2);

    }

    // the question is to find the only repeating element in the array
    // if the max element of array is max then all the elements that lie from 1 to max should be present in array
    // only a single element in all these elements is repeating and that element could repeat any number of time
    public static int findRepeatingElements(int[] arr){
        int slow=arr[0];
        int fast=arr[0];
        int n=arr.length;
        do{
            slow=arr[slow];
            fast=arr[arr[fast]];
        }while(slow!=fast);

        slow=arr[0];
        while(slow!=fast){
            slow=arr[slow];
            fast=arr[fast];
        }
        return slow;
        
    }
    public static int myAttempt(int[] arr){
        int sum=0;
        int n=arr.length;
        int max=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(arr[i]>max){
                max=arr[i];
            }
        }
        int maxsum=0;
        for(int i=0;i<max;i++){
            maxsum+=(i+1);
        }
        //int extrareps=n-max;
        // for variant version
        int extrareps=n-(max+1);
        int extrasum=sum-maxsum;
        int repele=extrasum/extrareps;
        return repele;
    }

    // this is another variant of this question
    // in this the if there is a max element then all elements starting from 0 to max should be present in the array
    //rest rules are same that there could be only a single element that could repeat but could repeat any number of time
    public static int findRepeatingElement2(int[] arr){
        int slow=arr[0]+1;
        int fast=arr[0]+1;
        do{
            slow=arr[slow]+1;
            fast=arr[arr[fast]+1]+1;
        }while(slow!=fast);
        slow=arr[0]+1;
        while(slow!=fast){
            slow=arr[slow]+1;
            fast=arr[fast]+1;
        }
        return slow-1;

    }
}
