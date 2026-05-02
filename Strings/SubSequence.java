import java.util.*;
public class SubSequence {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        System.out.println(isSubSequence(s1, s2, s1.length(), s2.length()));
    }
    public static boolean isSubSequence(String s1,String s2,int n,int m){
        int j=0;
        for(int i=0;i<n && j<m;i++){
            if(s1.charAt(i)==s2.charAt(j)){
                j++;
            }
        }
        return (j==m);
    }
}
