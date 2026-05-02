import java.util.*;
public class equillibriumPoint {

    //check if the array can be divided into 3 segments of equal sum
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(checkEquillibriumPoint(arr,n));
    }
    public static boolean checkEquillibriumPoint(int[] arr,int n){
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
        }
        int fs=0;   //first segment
        int ind=0;
        boolean foundFS=false;
        for(int i=0;i<n;i++){
            fs+=arr[i];
            if(3*fs==sum){
                foundFS=true;
                ind=i;
                break;
            }
        }
        int ss=0;   //second segment
        if(foundFS==true){
            for(int i=ind+1;i<n;i++){
                ss+=arr[i];
                if(3*ss==sum){
                    return true;
                }
            }
        }
        return false;
    }
}
