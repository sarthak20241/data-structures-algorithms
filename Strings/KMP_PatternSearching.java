import java.util.*;
public class KMP_PatternSearching{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        kmpPatternSearching(s1, s2);
       
    }

    public static void kmpPatternSearching(String txt,String pat){
        int n=txt.length();
        int m=pat.length();
        int[] lps=getLPSarray(pat);
        int i=0;
        int j=0;
        while(i<n){
            if(pat.charAt(j)==txt.charAt(i)){
                i++;
                j++;
            }
            if(j==m){
                System.out.println("At Index "+(i-j));
                j=lps[j-1];
            }
            else if(i<n && pat.charAt(j)!=txt.charAt(j)){
                if(j==0){
                    i++;
                }
                else{
                    j=lps[j-1];
                }
            }
        }
    }
    // function to get longest proper prefix suffix array
    public static int[] getLPSarray(String s){
        int n=s.length();
        int[] lps=new int[n];
        int len=0;
        lps[0]=0;
        int i=1;
        while(i<n){
            if(s.charAt(i)==s.charAt(len)){
                lps[i]=len+1;
                i++;
                len++;
            }
            else{
                if(len==0){
                    lps[i]=0;
                    i++;
                }
                else{
                    len=lps[len-1];
                }
            }
        }
        return lps;

    }
}