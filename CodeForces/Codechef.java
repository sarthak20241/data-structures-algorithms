import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{   static class Ball{
        int X;
        int P;
        Ball(int X,int P){
            this.X=X;
            this.P=P;
        }
    }
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int n=sc.nextInt();
            ArrayList<Ball> b=new ArrayList<Ball>();
            for(int i=0;i<n;i++){
                int X=sc.nextInt();
                int P=sc.nextInt();
                b.add(new Ball(X,P));
            }
            boolean[] isBack=new boolean[n];
            
            //Arrays.fill(isBack,false);
            isBack[0]=true;
            for(int i=1;i<n;i++){
                Ball pre=b.get(i-1);
                int pX=pre.X;
                Ball curr=b.get(i);
                int cX=curr.X;
                int cP=curr.P;
                if(isBack[i-1]==true && cX-cP<=pX){
                    isBack[i]=true;
                }
            }
            boolean[] isForward=new boolean[n];
            isForward[n-1]=true;
            for(int i=n-2;i>=0;i--){
                Ball nex=b.get(i+1);
                int nX=nex.X;
                Ball curr=b.get(i);
                int cX=curr.X;
                int cP=curr.P;
                if(isForward[i+1]==true && cX+cP>=nX){
                    isForward[i]=true;
                }
            }
            System.out.println("Forward");
            for(int i=0;i<n;i++){
                System.out.print(isForward[i]+" ");
            }
            System.out.println();
            System.out.println("Back");
            for(int i=0;i<n;i++){
                System.out.print(isBack[i]+" ");
            }
            boolean isPossible=false;
            for(int i=1;i<=n-1;i++){
                if(isBack[i-1] && isForward[i]){
                    isPossible=true;
                    break;
                }
            }
            
            if(!isPossible){
                int trial=1;
                int i=0;
                //move forward from 0
                while(i<n-1){
                    Ball curr=b.get(i);
                    int cX=curr.X;
                    int cP=curr.P;
                    Ball nex=b.get(i+1);
                    int nX=nex.X;
                    if(cX+cP>=nX){
                        i++;
                    }
                    else{
                        break;
                    }
                }
                if(i==n-1){
                   isPossible=true; 
                }
                //trial 2
                else{
                    //from that position to end 
                    if(isForward[i+1]){
                        isPossible=true;
                    }
                    else{
                        //from end to that position
                        int j=0;
                        while(j>=i+1){
                            Ball curr=b.get(j);
                            int cX=curr.X;
                            int cP=curr.P;
                            Ball pre=b.get(j-1);
                            int pX=pre.X;
                            if(cX-cP<=pX){
                                j--;
                            }
                            else{
                                break;
                            }
                        }
                        if(j==i+1){
                            isPossible=true;
                        }
                    }
                }
                
                //from end to start 
                if(!isPossible){
                    i=n-1;
                    while(i>=0){
                        Ball curr=b.get(i);
                        int cX=curr.X;
                        int cP=curr.P;
                        Ball pre=b.get(i-1);
                        int pX=pre.X;
                        if(cX-cP<=pX){
                            i--;
                        }
                        else{
                            break;
                        }
                    }
                    if(i==0){
                        isPossible=true;
                    }
                    else if(isBack[i-1]){
                        isPossible=true;
                    }
                    else{
                        int j=0;
                        //from start to i-1
                        while(j<=i-1){
                            Ball curr=b.get(j);
                            int cX=curr.X;
                            int cP=curr.P;
                            Ball nex=b.get(j+1);
                            int nX=nex.X;
                            if(cX+cP>=nX){
                                j++;
                            }
                            else{
                                break;
                            } 
                        }
                        if(j==i-1){
                            isPossible=true;
                        }
                    }
                }
                
            }
            if(isPossible){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
	}
}
