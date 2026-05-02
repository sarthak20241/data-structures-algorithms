import java.util.*;
public class largeAddition {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        while(t--!=0){
            String x=sc.nextLine();
            int n=x.length();
            if(x.charAt(0)!='1' || x.charAt(n-1)=='9'){
                System.out.println("NO");
            }
            else{
                boolean no=false;
                for(int i=1;i<n-1;i++){
                    if(x.charAt(i)=='0'){
                        System.out.println("NO");
                        no=true;
                        break;
                    }
                }
                if(!no){
                    System.out.println("YES");
                }
            }
        }
    }
}
