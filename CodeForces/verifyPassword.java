import java.util.*;


public class verifyPassword{
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int n=sc.nextInt();
            sc.nextLine();
            String pass=sc.nextLine();
            // System.out.println(pass);
            System.out.println(verify(pass)?"YES":"NO");
        }
    }
    public static boolean verify(String pass){
        int ind=0;
        int last=-1;
        while(ind<pass.length() && pass.charAt(ind)-'0'<=9 && pass.charAt(ind)-'0'>=0){
            
            int curr=pass.charAt(ind)-'0';
            // System.out.println(curr);
            if(curr<last){
                return false;
            }
            last=curr;
            ind++;
        }
        char lst='a';
        for(;ind<pass.length();ind++){
            char curr=pass.charAt(ind);
            // System.out.println(curr);
            if(!Character.isAlphabetic(pass.charAt(ind))){
                return false;
            }
            int diff=curr-lst;
            if(diff<0){
                return false;
            }
            lst=curr;
        }
        return true;
            
    }
}