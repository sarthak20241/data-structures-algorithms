import java.util.*;

public class MajorityElement {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++) {
            arr[i]=sc.nextInt();
        }
        System.out.println(majorityelement(arr));   //prints the index of the majority Element
        //if no majority Element then it prints -1

    }

    //gfg soln
    //optimised
    //majority element-- an element which occurs more than n/2 times in the array is the majority element of that array
    static int majorityelement(int[] arr) {

        //finding the most suitable element to check for a majority Element
        int count=1;
        int res=0;
        //we are adding 1 to count if the current element is same as that of element at res posn else we subtract -1 from count
        //once the count becomes 0 then we update the res to the current element
        //basically here we are just searching for an element whose count does add up to more than 0 as it will mean that either it is a majority element or it has the highest frequency in array
        for(int i=1; i<arr.length; i++) {
            if(arr[i]==arr[res]){
                count++;
            }
            else{
                count--;
            }
            if(count==0){
                res=i;
                count=1;
            }
        }
        count=0;
        for(int i=0;i<arr.length;i++) {
            if(arr[i]==arr[res]){
                count++;
            }
        }
        if(count>arr.length/2){
            return res;
        }   
        else{
            return -1;
        }
      
    }

    //my attempt
    static int majorityElement(int[] arr) {
        // ArrayList<Integer> count = new ArrayList<Integer>();
        Arrays.sort(arr);
        int count=1;
        for(int i = 1; i < arr.length; i++) {
            if(arr[i-1]==arr[i]){
                count++;
            }
            else{
                count=1;
            }
            if(count>arr.length/2){
                return i;
            }
        }
        return -1;
    }
}
