/* package codechef; // don't place package name! */

import java.util.*;
import java.lang.*;
import java.io.*;

/* Name of the class has to be "Main" only if the class is public. */
class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t--!=0){
			int n=sc.nextInt();
			int[] arr=new int[n];
			for(int i=0; i<n; i++){
				arr[i]=sc.nextInt();
			}
			// int min=arr[0];
			// for(int i=1;i<n;i++){
			// 	if(arr[i]<min){
			// 		min=arr[i];
			// 	}
			// }
			//System.out.println("min"+min);
			Arrays.sort(arr);
			int sum=0;
			for(int i=0;i<n;i++){
				sum+=gcd(arr[i],arr[n-1-i]);
			}
			System.out.println(sum);

		}
	}
	static int gcd(int a, int b){
		if(b==0){
			return a;
		}
		else{
			return gcd(b,(a%b));
		}
	}
}
