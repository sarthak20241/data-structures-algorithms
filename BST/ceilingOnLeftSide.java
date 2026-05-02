import java.util.*;
public class ceilingOnLeftSide{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }

    }
    //prints the ceiling on the left side of current element in array if no ceiling present then prints -1;
    public static void ceilingOnLeft(int[] arr){
        System.out.println(-1);
        TreeSet<Integer> set=new TreeSet<Integer>();
        set.add(arr[0]);
        int n=arr.length;
        for(int i=1; i<n; i++){
            if(set.ceiling(arr[i])!=null){
                System.out.println(set.ceiling(arr[i]));
            }
            else{
                System.out.println(-1);
            }
            set.add(arr[i]);
        }
    }
}

