import java.util.*;

public class squareRoot {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("Square root = "+calcFloorOfSqrt(n));
        sc.close();
    }
    public static int calcFloorOfSqrt(int n){
        int low=1;
        int high=n;
        int ans=-1;
        while(low<=high){
            int mid=(low+high)/2;
            int msq=mid*mid;
            if(msq==n){
                return mid;
            }
            else if(mid*mid>n){
                high=mid-1;
            }
            else{
                low=mid+1;
                ans=mid;
            }
            
        }
        return ans;
    }
}
