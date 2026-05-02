import java.util.*;
public class xaxis {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int[] X=new int[3];
            X[0]=sc.nextInt();
            X[1]=sc.nextInt();
            X[2]=sc.nextInt();
            Arrays.sort(X);
            System.out.println((X[2]-X[1])+(X[1]-X[0]));
        }
    }
}
