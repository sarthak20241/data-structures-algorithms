import java.util.*;
public class FrequenciesInSortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);   //intially the array given should be sorted but agr koi kameena user sorted array input nhi krega then uske liye
        frequenciesInSortedArray(arr); 
    }
    static void frequenciesInSortedArray(int[] arr) {
        if(arr.length>=1)
        {
            int ele=arr[0];
            int count=1;
            for(int i=1;i<arr.length;i++) {
                if(arr[i]==ele){
                    count++;
                }
                else{
                    System.out.println(ele+" "+count);
                    ele=arr[i];
                    count=1;
                }
            }
            System.out.println(ele+" "+count);

        }
        // if(arr.length==1){
        //     System.out.println(arr[0]+" "+1);
        // }
    }
}
