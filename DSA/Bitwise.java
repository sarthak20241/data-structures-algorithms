// { Driver Code Starts
//Initial Template for Java
import java.io.*;
import java.util.*;


 // } Driver Code Ends
//User function Template for Java

class Solution{
    
   	public static void main (String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int N=sc.nextInt();
        int[] arr=new int[N];
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
        }
		int max=0;
        ArrayList<Integer> poss=new ArrayList<Integer>();
        ArrayList<Integer> a=new ArrayList();
        for(int i=0;i<N;i++) 
        {   poss.add(i);
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("max = "+max);
        System.out.println("pos elements at start");
        for(int i=0;i<poss.size();i++){
            System.out.println(poss.get(i));
        }
        int n=(int)(Math.log(max)/Math.log(2))+1;
        System.out.println("Number of bits = "+n);
        ArrayList<Integer> ma=new ArrayList();
        while((n)>0){
            int flag=0;
            System.out.println("Addition in a");
            for(int i=0;i<poss.size();i++){
                if(((arr[poss.get(i)]>>(n-1))&1)==1){
                    System.out.println("Number is "+arr[poss.get(i)]+" bit for n = "+n+" = "+(arr[poss.get(i)]>>(n-1)));
                    flag++;
                    a.add(poss.get(i));
                    //int ind=a.indexOf(i);
                    System.out.println(poss.get(i));
                }
                
            }
            if(poss.size()==2){
                System.out.println(arr[poss.get(0)]);
                System.out.println(arr[poss.get(1)]);
                break;
            }
            if(flag>=2){
                System.out.println("elements of a");
                for(int i=0;i<a.size();i++)
                {
                    System.out.println(a.get(i));

                 }
                 
                System.out.println("Before deletion and deleting");
                
                for(int i=0;i<poss.size();i++){
                    System.out.print(poss.get(i)+" ");
                    if(!(a.contains(poss.get(i)))){
                        System.out.print(poss.get(i));
                        poss.remove(i);
                        i--;
                    }

                    System.out.println();
                    
                }
                a.clear();
                System.out.println("poss elements");
                for(int i=0;i<poss.size();i++)
                {
                    System.out.println(poss.get(i));
                }
            }
            else{
                a.clear();
            }
            
            n--;
        }
        int res=arr[poss.get(0)]&arr[poss.get(1)];
        System.out.println(res);

	}
}

  // } Driver Code Ends