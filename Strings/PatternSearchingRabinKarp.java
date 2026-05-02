import java.util.*;
public class PatternSearchingRabinKarp {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        RabinKarp(s1, s2);
    }

    static final int d=256;
    static final int q=101;

    public static void RabinKarp(String txt,String pat){
        int n=txt.length();
        int m=pat.length();
        int h=1;

        //calculating d^m-1
        for(int i=1;i<=m-1;i++){
            h=(h*d)%q;
        }
        int p=0;
        int t=0;

        //calculating hash value for first window
        for(int i=0;i<m;i++){
            p=((p*d)+pat.charAt(i))%q;
            t=((t*d)+txt.charAt(i))%q;
        }
        for(int i=0;i<=n-m;i++){
            if(p==t){
                boolean flag=true;
                for(int j=0;j<m;j++){
                    if(txt.charAt(i+j)!=pat.charAt(j)){
                        flag=false;
                        break;
                    }
                }
                if(flag){
                    System.out.println("At Index "+i);
                }
            }
            else if(i<n-m){
                // calculating hash value
                t=((d*(t-txt.charAt(i)*h))+txt.charAt(i+m))%q;

                //in case of negative value you can add q to it as for eg if we do %13 then -3 is equivalent to 10 so we can add 13 to -3 to obtain 10
                if(t<0){
                    t+=q;
                }
            }
        }
    }
}
