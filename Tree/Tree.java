import java.util.*;


public class Tree{
    public static void main(String[] args){
        
    }
}

class BinaryTree{
    //left root right
    public void InorderTraversal(Node root){
        if(root!=null){
            InorderTraversal(root.left);
            System.out.print(root.key+" ");
            InorderTraversal(root.right);
        }
    }
    //root left right
    public void PreOrderTraversal(Node root){
        if(root!=null){
            System.out.print(root.key+" ");
            PreOrderTraversal(root.left);
            PreOrderTraversal(root.right);
        }
    }
    public void PostOrderTraversal(Node root){
        if(root!=null){
            PostOrderTraversal(root.left);
            PostOrderTraversal(root.right);
            System.out.print(root.key+" ");
        }
    }
    public void iterativeInorderTraversal(Node root){
        Node curr=root;
        Stack<Node> st=new Stack<Node>();
        while(curr!=null || !st.isEmpty()){
            while(curr!=null){
                st.push(curr);
                curr=curr.left;
            }
            curr=st.pop();
            System.out.print(curr.key+" ");
            curr=curr.right;
        }
    }

    public void iterativePreorderTraversal(Node root){
        Node curr=root;
        Stack<Node> st=new Stack<Node>();
        while(curr!=null || !st.isEmpty()){
            while(curr!=null){
                System.out.print(curr.key+" ");
                st.push(curr);
                curr=curr.left;
            }
            curr=st.pop();
            curr=curr.right;
        }
    }
    public void iterativePreorderTraversal2(Node root){
        if(root==null){
            return;
        }
        Stack<Node> st=new Stack<Node>();
        st.push(root);
        Node curr=root;
        while(!st.isEmpty()){
            curr=st.pop();
            System.out.print(curr.key+" ");
            if(curr.right!=null){
                st.push(curr.right);
            }
            if(curr.left!=null){
                st.push(curr.left);
            }
        }
    }

    public void iterativePreorderTraversal3(Node root){
        if(root==null){
            return;
        }
        Stack<Node> st=new Stack<Node>();

        Node curr=root;
        while(curr!=null || !st.isEmpty()){
            while(curr!=null){
                System.out.print(curr.key+" ");
                if(curr.right!=null){
                    st.push(curr.right);
                }
                curr=curr.left;
            }
            if(!st.isEmpty()){
                curr=st.pop();
            }
        }
    }
    
    public int height(Node root){
        if(root==null){
            return 0;
        }
        return Math.max(height(root.left),height(root.right))+1;
    }

    public void NodeAtDistanceK(Node root,int k){
        if(root==null){
            return;
        }
        if(k==0){
            System.out.print(root.key+" ");
        }
        else{
            NodeAtDistanceK(root.left,k-1);
            NodeAtDistanceK(root.right,k-1);
        }
    }

    //breadth first search
    public void levelOrderTraversal(Node root){
        if(root==null){
            return;
        }
        Queue<Node> q=new LinkedList<Node>();
        q.add(root);

        while(!q.isEmpty()){
            Node curr=q.poll();
            System.out.print(curr.key+" ");
            if(curr.left!=null){
                q.offer(curr.left);
            }
            if(curr.right!=null){
                q.offer(curr.right);
            }
        }
    } 

    //converting binary tree to doubly linked list
    //the order of nodes should be inorder traversal
    Node prev=null;
    public Node convertBinaryTreetoDLL(Node root){
        if(root==null){
            return root;
        }
        Node head=convertBinaryTreetoDLL(root.left);
        if(prev==null){
            head=root;
        }
        else{
            root.left=prev;
            prev.right=root;
        }
        prev=root;
        convertBinaryTreetoDLL(root.right);
        return head;
    }

    //insert a new line after every level is processed
    //once a level is processed we add a null to the queue.and when we encounter null it means that the current level is processed and it means all the elements of the next level are now in queue
    //so we simply add one more null to the end of queue;
    public void printNodesLineByLine(Node root){
        if(root==null){
            return;
        }
        Queue<Node> q=new LinkedList<Node>();
        q.add(root);

        while(q.size()>=1){
            Node curr=q.poll();
            if(curr==null){
                System.out.println();
                q.offer(null);
                continue;
            }
            System.out.print(curr.key+" ");
            if(curr.left!=null){
                q.offer(curr.left);
            }
            if(curr.right!=null){
                q.offer(curr.right);
            }
        }
    }

    public void printNodesLineByLine2(Node root){
        if(root==null){
            return;
        }
        Queue<Node> q=new LinkedList<Node>();
        q.add(root);

        while(!q.isEmpty()){
            int count=q.size();
            for(int i=0;i<count;i++){
                Node curr=q.poll();
                System.out.print(curr.key+" ");
                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }
            }
        }
    }
    public int getSize(Node root){
        if(root==null){
            return 0;
        }
        return 1+getSize(root.left)+getSize(root.right);
    }

    public int maxInBinaryTree(Node root){
        if(root==null){
            return Integer.MIN_VALUE;
        }

        return Math.max(root.key,Math.max(maxInBinaryTree(root.left), maxInBinaryTree(root.right)));
    }

    int maxlevel=0;
    void printLeft(Node root,int level){
        if(root==null){
            return;
        }
        if(maxlevel<level){
            System.out.print(root.key+" ");
            maxlevel=level;
        }
        printLeft(root.left, level+1);
        printLeft(root.right, level+1);
    }


    public void printLeftMostOfEachLevel(Node root){
        printLeft(root,1);
    }

    public void printLeftMostOfEachLevel2(Node root){
        if(root==null){
            return;
        }
        Queue<Node> q=new LinkedList<Node>();
        q.add(root);

        while(!q.isEmpty()){
            int count=q.size();
            for(int i=0;i<count;i++){
                Node curr=q.poll();
                if(i==0){
                    System.out.print(curr.key+" ");
                }
                
                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }
            }
        }
    }

    public boolean childrensumproperty(Node root){
        if(root==null){
            return true;
        }
        if(root.left==null && root.right==null){
            return true;
        }
        int sum=0;
        if(root.left!=null){
            sum+=root.left.key;
        }
        if(root.right!=null){
            sum+=root.right.key;
        }
        return (sum==root.key) && (childrensumproperty(root.left)) && childrensumproperty(root.right);
    }
    //return -1 if not balanced else returns a positive value which is the height of the tree
    public int isBalancedTree(Node root){
        if(root==null){
            return 0;
        }
        int lh=isBalancedTree(root.left);
        if(lh==-1){
            return -1;
        }
        int rh=isBalancedTree(root.right);
        if(rh==-1){
            return -1;
        }
        if(Math.abs(lh-rh)>1){
            return -1;
        }
        else{
            return Math.max(lh,rh)+1;
        }
    }

    public int maximumWidth(Node root){
        if(root==null){
            return 0;
        }
        Queue<Node> q=new LinkedList<Node>();
        q.add(root);
        int res=0;
        while(!q.isEmpty()){
            int count=q.size();
            res=Math.max(res,count);
            for(int i=0;i<count;i++){
                Node curr=q.poll();
                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }
            }
        }
        return res;
    }

    //function to construct a doubly linked list from pre order and in order traversal
    int preIndex=0;
    //'is' is the start index in Inorder and 'ie' is the end index in Inorder
    //intitially both is is 0 and ie is end-1
    public Node constructABinaryTree(Node[] in, Node[] pre, int is,int ie){
        if(is>ie){
            return null;
        }

        Node root=pre[preIndex++];
        int inIndex=is;
        for(int i=is;i<=ie;i++){
            if(in[i].key==root.key){
                inIndex=i;
                break;
            }
        }
        root.left=constructABinaryTree(in, pre, is, inIndex-1);
        root.right=constructABinaryTree(in, pre, inIndex+1,ie);
        return root;
    }

    public void treeTraversalSpiralForm(Node root){
        if(root==null){
            return;
        }
        Stack<Node> s1=new Stack<Node>();
        Stack<Node> s2=new Stack<Node>();
        s1.push(root);
       

        while(!s1.isEmpty() || !s2.isEmpty()){
            while(!s1.isEmpty()){
                int size=s1.size();
                for(int i=0;i<size;i++){
                    Node curr=s1.pop();
                    System.out.print(curr.key+" ");

                    if(curr.left!=null){
                        s2.push(curr.left);
                    }
                    if(curr.right!=null){
                        s2.push(curr.right);
                    }

                }
            }
            System.out.println();
            while(!s2.isEmpty()){
                int size=s2.size();
                for(int i=0;i<size;i++){
                    Node curr=s2.pop();
                    System.out.print(curr.key+" ");

                    if(curr.right!=null){
                        s1.push(curr.right);
                    }
                    if(curr.right!=null){
                        s1.push(curr.left);
                    }

                }
            }
            System.out.println();
            
        }
    }

    int res=0;
    //note this function return height the output of the function is stored in the class variable res defined above
    public int calculateDiameter(Node root){
        if(root==null){
            return 0;
        }
        int lh=calculateDiameter(root.left);
        int rh=calculateDiameter(root.right);

        res=Math.max(res,1+lh+rh);  //updating max diameter
        return 1+Math.max(lh,rh); //returning height
    }

    //find least common ancestor betwen two nodes
    //assuming both the nodes are present in the tree
    public Node findLCA(Node root, int n1,int n2){
        if(root==null){
            return null;
        }
        if(root.key==n1 || root.key==n2){
            return root;
        }
        Node lca1=findLCA(root.left,n1,n2);
        Node lca2=findLCA(root.right,n1,n2);
        if(lca1!=null && lca2!=null){
            return root;
        }
        if(lca1!=null){
            return lca1;
        }
        else{
            return lca2;
        }
    }


    //note this function returns the height of tree the ress has the answer to it
    class Distance{
        int val;
        Distance(int val){
            this.val=val;
        }
    }
    int ress=0;
    public int timeToBurnTreeFromLeaf(Node root,int leaf,Distance dist){
        if(root==null){
            return 0;
        }
        if(root.key==leaf){
            dist.val=0;
            return 1;
        }
        Distance ldist=new Distance(-1);
        Distance rdist=new Distance(-1);

        int lh=timeToBurnTreeFromLeaf(root.left,leaf,ldist);
        int rh=timeToBurnTreeFromLeaf(root.right,leaf,rdist);

        if(ldist.val!=-1){
            dist.val=ldist.val+1;
            ress=Math.max(dist.val+rh,ress);
        }
        if(rdist.val!=-1){
            dist.val=rdist.val+1;
            ress=Math.max(dist.val+lh,ress);
        }

        return 1+Math.max(lh,rh);
    }

    public int countNodesInCompleteTree(Node root){
        Node curr=root;
        int lh=0;
        while(curr!=null){
            curr=curr.left;
            lh++;
        }
        curr=root;
        int rh=0;
        while(curr!=null){
            curr=curr.right;
            rh++;
        }
        if(lh==rh){
            return (int)Math.pow(2,lh)-1;
        }
        return 1+countNodesInCompleteTree(root.left)+countNodesInCompleteTree(root.right);
    }


    //serialization and deserialization of tree
    public void serialization(Node root,ArrayList<Integer> s){
        if(root==null){
            s.add(-1);
            return;
        }
        s.add(root.key);
        serialization(root.left,s);
        serialization(root.right, s);
    }
    int index=0;
    public Node deserialization(ArrayList<Integer> s){
        if(index==s.size()){
            return null;
        }
        if(s.get(index)==-1){
            return null;
        }
        Node root=new Node(s.get(index));
        index++;
        root.left=deserialization(s);
        root.right=deserialization(s);
        return root;
    }

}

class Node{
    int key;
    Node left;
    Node right;

    Node(int key){
        this.key=key;
    }
}