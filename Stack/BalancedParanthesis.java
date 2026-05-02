import java.util.*;
public class BalancedParanthesis {

    static ArrayDeque<Character> st=new ArrayDeque<Character>();
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String brackseq=sc.nextLine();
        
        System.out.print(isBalancedParanthesis(brackseq));
    }

    static boolean isBalancedParanthesis(String s){
        int n=s.length();
        for(int i=0;i<n;i++){
            if(checkOpening(s.charAt(i))){
                st.push(s.charAt(i));
            }
            else if(st.isEmpty()){
                return false;
            }
            else if(matching(st.peek() ,s.charAt(i))){
                st.pop();
            }
            else{
                return false;
            }
        }
        return st.isEmpty();
    }
    static boolean matching(char a, char b){
        return (a=='(' && b==')') || (a=='[' && b==']') || (a=='{' && b=='}');
    }

    static boolean checkOpening(char c){
        return c=='(' || c=='[' || c=='{';
    }

}


