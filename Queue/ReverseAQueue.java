import java.util.LinkedList; 
import java.util.*; 
import java.util.Queue;

public class ReverseAQueue { 
	
	static Queue<Integer> reverse(Queue<Integer> q) 
	{ 
        Stack<Integer> st=new Stack<Integer>();
        while(!q.isEmpty()){
            st.push(q.poll());
        }
        while(!st.isEmpty()){
            q.offer(st.pop());
        }
        return q;
	} 

    //recursive function to reverse a queue
    static void recReverse(Queue<Integer> q){
        if(q.isEmpty()){
            return;
        }
        int val=q.poll();
        recReverse(q);
        q.offer(val);
    }

 
	public static void main(String args[]) 
	{ 
		Queue<Integer> queue = new LinkedList<Integer>(); 
        Queue<String> quee = new LinkedList<>();
		queue.add(12); 
		queue.add(5); 
		queue.add(15); 
		queue.add(20); 
	
		queue=reverse(queue); 

	} 
} 

