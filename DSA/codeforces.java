//import java.rmi.server.RemoteCall;
import java.util.*;
public class codeforces {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int a=sc.nextInt();
            int b=sc.nextInt();
            int c=sc.nextInt();
            int d=sc.nextInt();
            int ad=a*d;
            int bc=b*c;
            if(bc==ad){
                System.out.println(0);
            }
            else if(ad==0||bc==0){
                System.out.println(1);
            }
            else if(ad%bc==0 || bc%ad==0){
                System.out.println(1);
            }
            else{
                System.out.println(2);
            }
            // if(a/b==c/d && a%b==c%d){
            //     // System.out.println("hi");
            //     // System.out.println("a= "+a);
            //     System.out.println(0);
            // }
            // else if(a==0 ||c==0){
            //     System.out.println(1);
            // }
            // else if((a%c==0||c%a==0)){
            //     if(gcd(b,d)>1 || (b==1||d==1)){
            //         System.out.println(1);
            //     }
            //     else{
            //         System.out.println(2);
            //     }
            // }
            // else if((b%d==0||d%a==0)){
            //     if(gcd(c,a)>1 ||(c==1||a==1)){
            //         System.out.println(1);
            //     }
            //     else{
            //         System.out.println(2);
            //     }
            // }
            // else{
            //     System.out.println(2);
            // }
        }
    }
    static int gcd(int a, int b){
		if(b==0){
			return a;
		}
		else{
			return gcd(b,(a%b));
		}
	}
    
    
}
