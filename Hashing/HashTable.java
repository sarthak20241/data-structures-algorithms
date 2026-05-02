import java.util.*;

public class HashTable {
    int Bucket;
    ArrayList<LinkedList<Integer>> table;

    HashTable(int b){
        Bucket=b;
        table=new ArrayList<LinkedList<Integer>>();
        for(int i=0;i<b;i++){
            table.add(new LinkedList<Integer>());
        }
    }

    void insertKey(int key){
        int idx=key%Bucket;
        LinkedList<Integer> chain=table.get(idx);
        chain.add(key);
    }
    void deleteKey(int key){
        int idx=key%Bucket;
        LinkedList<Integer> chain=table.get(idx);
        chain.remove((Integer)key);
    }
    boolean searchKey(int key){
        int idx=key%Bucket;
        LinkedList<Integer> chain=table.get(idx);
        return chain.contains(key);
    }
}