// { Driver Code Starts
//Initial Template for Java

import java.util.*;
import java.lang.*;
import java.io.*;
import java.math.BigInteger;


 // } Driver Code Ends
//User function Template for Java

class Solution2{
    
    //Function to return sum of count of set bits in the integers from 1 to n.
    public static int countSetBits(int n){
        if(n==0)
        {
            return 0;
        }
        int res=0;
        while(n!=0)
        {
            int x=greatestpowerof2(n);
            System.out.println("hi");
            int before2raisetox=(1<<(x-1))*x;   //2^x-1 *x
            int msbbitsafter2raisetox=n-(1<<x)+1;
            int rest=n-(1<<x);
            res=res+before2raisetox+msbbitsafter2raisetox;
            n=rest;
            
        }
        return res;
        
    }
    public static int greatestpowerof2(int n)
    {   int x=0;
        while(n>=(1<<x))
        {
            x++;
        }
        System.out.println(x-1);
        return x-1;
    }
}

// { Driver Code Starts.

// Driver code
public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();//testcases
		int x, n;
		while(t-->0) {
	        n = sc.nextInt();//input n

		    Solution2 obj = new Solution2();

		    System.out.println(obj.countSetBits(n));//calling countSetBits() method
		}
	}
}
  // } Driver Code Ends