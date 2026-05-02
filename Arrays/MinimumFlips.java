import java.util.*;

//This program finds minimum number of flips required to make all elements of binary array equal.
//u can flip all the elements with same value that are adjacent to each other together
public class MinimumFlips {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        //size of array
        int n=sc.nextInt();
        //binary int array
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        minimumflips2(arr);
    }
    static int minimumflips(int[] arr){
        int fe=arr[0];
        int flip1=-1;
        int flip0=-1;
        if(fe==1){
            flip1++;
        }
        else{
            flip0++;
        }

        for(int i=1;i<arr.length;i++){
            if(arr[i]==1){
                while(arr[i]!=0) {
                    i++;
                }
                flip1++;
            }
            else if(arr[i]==0){
                while(arr[i]==0) {
                    i++;
                }
                flip0++;
            }
        }
        if(flip1>-1 && flip0>-1){
            System.out.println(Math.min(flip1,flip0));
        }
        else{
            System.out.println(0);
        }
        return 0;
    }
    
    //GFG Method

    //we always need to flip the second group present in the binary array
    // since there can be only 2 cases a) no. of grp of 0s =no. of grp of 1s b) there is a difference of 1 in no. of grp of 0s and grp of 1s
    //in case b) the second grp should be flipped to get minimum flips
    // in both cases if we just flip the second grp present then we can make all the elements equal in minimum flips
    static int minimumflips2(int[] arr){
        //first element or the element of first group
        int fe=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]!=arr[i-1]){
                if(arr[i]!=fe){
                    System.out.print("From "+i+" to ");
                }
                else{
                    System.out.println((i-1));
                }
            }

        }
        // this will be used for the last group
        if(arr[arr.length-1]!=arr[0]){
            System.out.println(arr.length-1);
        }

        return 0;
    }
}
