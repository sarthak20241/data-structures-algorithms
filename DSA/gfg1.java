//{ Driver Code Starts
//Initial Template for Java

import java.io.*;
import java.util.*;

public class gfg1 {
    public static void main (String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim()); //Inputting the testcases
        
        //while testcases exist
        while(t-->0){
            
            String inputLine1[] = br.readLine().trim().split(" ");
            int n = Integer.parseInt(inputLine1[0]);
            int k = Integer.parseInt(inputLine1[1]);
            
            ArrayList<Integer> arr = new ArrayList<>();            
            String inputLine2[] = br.readLine().trim().split(" ");
            for(int i=0; i<n; i++){
                arr.add(Integer.parseInt(inputLine2[i]));
            }
            
            Solution3 obj = new Solution3();
            obj.reverseInGroups(arr, n, k);
            
            StringBuffer str = new StringBuffer();
            for(int i=0; i<n; i++){
                str.append(arr.get(i) + " ");
            }
            System.out.println(str);
        }
    }
}


// } Driver Code Ends


//User function Template for Java

class Solution3 {
    //Function to reverse every sub-array group of size k.
    void reverseInGroups(ArrayList<Integer> arr, int n, int k) {
        // code here
        int grp=0;
        int nk=k;
        System.out.println((int)Math.ceil((double)n/(double)k));
        for(int i=0;i<(int)Math.ceil((double)n/(double)nk);i++){
            if(k>n){
                reverseSubarray(arr,grp,n-1);
                System.out.println("hi");
                break;
            }
            reverseSubarray(arr,grp,grp+k-1);
              
            if(grp+k<n){
                grp+=k;
            }
            if(grp+k>=n){
                
                k=n-grp;
            }
        }
    }
    void reverseSubarray(ArrayList<Integer> arr,int s,int e){
        System.out.println("reverseSubarray");
        while(s<e){
            int temp=arr.get(s);
            arr.set(s,arr.get(e));
            arr.set(e,temp);
            
            e--;
            s++;
        }
    }
}
