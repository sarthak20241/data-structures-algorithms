//{ Driver Code Starts
import java.io.*;
import java.util.*;
import java.lang.*;

  public class LRUDesign {

    public static void main(String[] args) throws IOException {
        BufferedReader read =
            new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(read.readLine());

        while (t-- > 0) {

            int capacity = Integer.parseInt(read.readLine());
            int queries = Integer.parseInt(read.readLine());
            LRUCache cache = new LRUCache(capacity);
            String str[] = read.readLine().trim().split(" ");
            int len = str.length;
            int itr = 0;

            for (int i = 0; (i < queries) && (itr < len); i++) {
                String queryType = str[itr++];
                if (queryType.equals("SET")) {
                    int key = Integer.parseInt(str[itr++]);
                    int value = Integer.parseInt(str[itr++]);
                    cache.set(key, value);
                }
                if (queryType.equals("GET")) {
                    int key = Integer.parseInt(str[itr++]);
                    System.out.print(cache.get(key) + " ");
                }
            }
            System.out.println();
        }
    }
}

// } Driver Code Ends


// design the class in the most optimal way

class LRUCache
{   static int cap;
    static HashMap<Integer,Integer> pairs=new HashMap<Integer,Integer>();
    static DoublyLinkedList d=null;
    
    //Constructor for initializing the cache capacity with the given value.
    LRUCache(int cap)
    {
        //code here
        this.cap=cap;
    }

    //Function to return value corresponding to the key.
    public static int get(int key)
    {
        // your code here
        if(pairs.containsKey(key)){
            d.putTheKeyAtBegin(key);
            return (int)pairs.get(key);
            
        }
        return -1;
    }

    //Function for storing key-value pair.
    public static void set(int key, int value)
    {
        // your code here
        if(pairs.containsKey(key)){
            pairs.put(key,value);
            d.putTheKeyAtBegin(key);
            
        }
        else{
            if(pairs.size()<cap){
                pairs.put(key,value);
                if(d==null){
                    d=new DoublyLinkedList(new Node(key));
                }
                else{
                    d.addNewKeyAtBegin(key);
                }
                
            }
            else{
                pairs.put(key,value);
                d.addNewKeyAtBegin(key);
                int keytoDelete=d.deleteFromEnd();
                pairs.remove(keytoDelete);
            }
        }
        
    }
}

class DoublyLinkedList{
    Node head;
    Node tail;
    DoublyLinkedList(Node head){
        this.head=head;
        this.tail=head;
    }
    
    public void addNewKeyAtBegin(int key){
        Node temp=new Node(key);
        if(head==null){
            head=temp;
            tail=temp;
            return;
        }
        
        temp.next=head;
        head.prev=temp;
        head=temp;
    }
    public int deleteFromEnd(){
        
        // Node prev=tail.prev;
        // if(prev!=null)
        //     tail.prev.next=null;
        //     tail.prev=null;
        // tail=prev;
        
        Node curr=head;
        while(curr.next!=null){
            curr=curr.next;
        }
        int key=curr.data;
        curr.prev.next=null;
        curr.prev=null;
        return key;
    }
    public void putTheKeyAtBegin(int key){
        Node curr=head;
        if(curr.data==key){
            return;
        }
        while(curr!=null){
            if(curr.data==key){
                curr.prev.next=curr.next;
                if(curr.next!=null){
                    curr.next.prev=curr.prev;
                }
                head.prev=curr;
                curr.next=head;
                curr.prev=null;
                head=curr;
                return;
            }
            curr=curr.next;
        }
    }
}

class Node{
    int data;
    Node next;
    Node prev;
    Node(int data){
        this.data=data;
    }
    
    
}
