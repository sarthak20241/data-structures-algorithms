import java.util.*;
public class Palindrome{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.println(isPal(str));
    }
    public static boolean isPal(String str){
        int begin=0;
        int end=str.length()-1;
        while(begin<end){
            if(str.charAt(begin)==(str.charAt(end))){
                begin++;
                end--;
            }
            else{
                return false;
            }
        }
        return true;

    }
}