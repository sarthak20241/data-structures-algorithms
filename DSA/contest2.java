import java.util.*;

public class contest2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int n=sc.nextInt();
            ArrayList<Integer> done=new ArrayList<Integer>();
            int i=n;
            int[] arr=new int[n];
            ArrayList<Integer> nd=new ArrayList<Integer>();
            while(i>=1){
                if(i%2==0 && !done.contains(i/2)){
                    arr[i-1]=i/2;
                    done.add(i/2);
                    if(!done.contains(i)){
                        nd.add(i);
                    }

                    
                }
                else if(i>n/2){
                    arr[i-1]=i;
                    done.add(i);
                }
                else{
                    arr[i-1]=nd.get(0);
                    done.add(nd.get(0));
                    nd.remove(0);
                    
                }
                i--;
            }
            for(int j=0;j<n;j++){
                System.out.print(arr[j]+" ");
            }
            System.out.println();
        }
    }
    
}
