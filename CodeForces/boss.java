import java.util.*;
public class boss {
    static class Attack implements Comparable<Attack> {
        int d;
        int ci;
        long c;
        Attack(int d, int ci) {
            this.d = d;
            this.ci = ci;
            c=ci+1;
        }
        public int compareTo(Attack a){
            if(this.c==a.c){
                return a.d-this.d;
            }
            if(this.c>=a.c){
                return 1;
            }
            return -1;
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int h=sc.nextInt();
            int n=sc.nextInt();
            PriorityQueue<Attack> pq=new PriorityQueue<Attack>();
            int[] d=new int[n];
            int[] c=new int[n];
            int sum=0;
            for(int i=0;i<n;i++){
                
                d[i]=sc.nextInt();
                sum+=d[i];
            }
            for(int i=0;i<n;i++){
                c[i]=sc.nextInt();
            }
            h-=sum;
            if(h>0){
                long turns=1;
                for(int i=0;i<n;i++){
                    pq.add(new Attack(d[i],c[i]));
                }
                while(h>0){
                    Attack a=pq.poll();
                    h-=a.d;
                    turns=a.c;
                    a.c+=a.ci;
                    pq.add(a);
                }
                System.out.println(turns);
            }
            else{
                System.out.println("1");
            }
        }
    }
}
