import java.util.*;
// checks if the two arrays contains same elements implies s1 and s2 are permutations of each other
public class Anagram {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        System.out.println(isSubSequence(s1, s2));
    }
    static final int CHAR=256;
    public static boolean isSubSequence(String s1,String s2){
        int[] count=new int[CHAR];
        if(s1.length()!=s2.length()){
            return false;
        }
        for(int i=0;i<s1.length();i++){
            count[s1.charAt(i)]++;
            count[s2.charAt(i)]--;
        }
        for(int i=0;i<CHAR;i++){
            if(count[i]!=0){
                return false;
            }
        }
        return true;
    }
}
