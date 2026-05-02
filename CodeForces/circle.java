import java.util.*;
public class circle {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int n=sc.nextInt();
            int m=sc.nextInt();
            sc.nextLine();
            char[][] g=new char[n][m];
            int maxH=0;
            int h=0;
            for(int i=0;i<n;i++){
                g[i]=sc.nextLine().toCharArray();
            }
            for(int i=0;i<n;i++){
                int cnt=0;
                for(int j=0;j<m;j++){
                    if(g[i][j]=='#'){
                        cnt++;
                    }
                }
                if(cnt>=maxH){
                    maxH=cnt;
                    h=i+1;
                }
                else{
                    break;
                }
            }
            int st=-1;
            int end=-1;
            for(int i=0;i<m;i++){
                if(st==-1 && g[h-1][i]=='#'){
                    st=i;
                    end=i;
                }
                else if(g[h-1][i]=='#'){
                    end=i;
                }
                
            }
            int mid=(st+end)/2;
            int k=mid+1;
            System.out.println(h+" "+k);
        }
    }
}
