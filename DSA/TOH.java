public class TOH {
    public static void main(String[] args)
    {
        System.out.println(hanoi(4,'A','C','B'));
    }
    public static int hanoi(int n,char from,char to, char using){
        int res=0;
        if(n==1){
            return 1;
        }
        else{
            res+=hanoi(n-1,'A','B','C')+hanoi(1,'A','C','B')+hanoi(n-1,'B','C','A');
        }
        return res;
    }
}
