import java.util.Scanner;


public class BST {
    static class Node
    {
        int k;
        Node left;
        Node right;
     
        Node(int d)
        {
            k = d;
            left = null;
            right = null;          
        }
    }
    
    static Node insert(int n,Node root)
    {   Node temp = new Node(n);

        if(root==null){
            root=temp;
            
        }
        else
        {   if(n<root.k)
            {
                root.left=insert(n,root.left);

            }
            else{
                root.right=insert(n,root.right);
            }
            return root;
        }
        return root;
    }
    static int min(Node root)
    {
        if(root==null)
        {
            System.out.println("EMPTY");
            return -1;
        }
        else
        {
            if(root.left==null)
            {
                return(root.k);

            }
            else
            {
                return min(root.left);
            }
        }
    }
    static int max(Node root)
    {
        if(root==null)
        {
            System.out.println("EMPTY");
            return -1;
        }
        else
        {
            if(root.right==null)
            {
                return(root.k);

            }
            else
            {
                return max(root.right);
            }
        }
    }

    
    static Node delete(Node root, int a)
    {
        
        if (root == null)
        {   return root;
        }
        
        if (a < root.k)
            root.left = delete(root.left,a);
        else if (a > root.k)
            root.right = delete(root.right, a);
 
        else {
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;
            root.k = min(root.right);
            root.right = delete(root.right, root.k);
        }
 
        return root;
    }
    Node root=null;
    public static void main(String[] args)
    {   
        Scanner s=new Scanner(System.in);
        Node root=null;
        int n=s.nextInt();
        String[] que=new String[n];
        int[] pr=new int[n];
        int l=0;
        for(int i=0;i<n;i++)
        {  
            que[i]=s.nextLine();
            switch(que[i])
            {
                case "INSERT":int a=s.nextInt();
                                root=insert(a,root);
                                break;
                case "DELETE":int c=s.nextInt();
                                root=delete(root,c);
                                break;
                case "MIN": if(min(root)!=-1);
                            {   pr[l]=min(root);
                                l++;
                            }
                            break;
                case "MAX": if(max(root)!=-1);
                            {   pr[l]=max(root);
                                l++;
                            }
                            break;           
            }
        }
        for(int i=0;i<n;i++)
        {   System.out.println(pr[i]);
        }
        s.close();
    }
}
