import java.util.*;
class Solution
{
    //Function to find list of all words possible by pressing given numbers.
   static ArrayList <String> possibleWords(int a[], int N)
    {   HashMap<Integer,String> map = new HashMap<Integer,String>();
        map.put(2,"abc");
        map.put(3,"def");
        map.put(4,"ghi");
        map.put(5,"jkl");
        map.put(6,"mno");
        map.put(7,"pqrs");
        map.put(8,"tuv");
        map.put(9,"wxyz");
        ArrayList<String> words = new ArrayList<String>();
        getWords(a,N,words,map,"",0);
        return words;
        // your code here  
    }
    static void getWords(int[] arr,int n,ArrayList<String> list,HashMap<Integer,String> map,String curr,int ind){
        
        
        if(ind==n){
            list.add(curr);
            return;
        }
        int key=arr[ind];
        String s=map.get(key);
        for(int j=0;j<s.length();j++){
            curr=curr+s.charAt(j);
           
            getWords(arr,n,list,map,curr,ind+1);
            curr=curr.substring(0,j);
        }
            
        
    }
}
