
import java.util.*;
public class newbie {
   public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int N=sc.nextInt();
        int[] arr=new int[N];
        int max=0;
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
            if(arr[i]>max){
                max=arr[i];
            }
        }
        //System.out.println("max "+max);
        int res=0;
        int pattern=0;
        int oldpattern=pattern;
        int bits=(int)(Math.log(max)/Math.log(2))+1;
        //int maxand=0;
        System.out.println("bits "+bits);
        for(int i=bits-1;i>=0;i--){
            pattern=(pattern)+(1<<i);
            System.out.println("pattern " + pattern);
            int count=0;
            for(int j=0;j<N;j++){
                if(((arr[j])&(pattern))>oldpattern){
                    count++;
                    //maxand=
                }
            }
            if(count>=2){
                res=pattern;
                oldpattern=pattern;
                System.out.println("hi");
            }
            else{
                pattern=oldpattern;
                System.out.println("bi");
            }
        }
        System.out.println(res);
    }
}
