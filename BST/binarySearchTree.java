import javax.swing.text.DefaultStyledDocument.ElementSpec;

public class binarySearchTree{
    public static void main(String[] args){

    }

}
class BST{
    Node root;

    //recursive search
    public boolean search(Node root,int key){
        if(root==null){
            return false;
        }
        if(root.key==key){
            return true;
        }
        else if(root.key<key){
            return search(root.right,key);
        }
        else{
            return search(root.left,key);
        }
    }

    //iterative search
    public boolean Itsearch(Node root,int key){
        while(root!=null){
            if(root.key==key){
                return true;
            }
            else if(root.key<key){
                root=root.right;
            }
            else{
                root=root.left;
            }
        }
        return false;
    }

    //recursive insert
    public Node insert(Node root, int key){
        if(root==null){
            return new Node(key);
        }
        if(root.key>key){
            root.left=insert(root.left,key);
        }
        else if(root.key<key){
            root.right=insert(root.right,key);
        }
        return root;
    }

    //iterative insert
    public Node Itinsert(Node root,int key){
        Node temp=new Node(key);
        Node parent=null;
        Node curr=root;
        while(curr!=null){
            parent=curr;
            if(curr.key>key){
                curr=curr.left;
            }
            else if(curr.key<key){
                curr=curr.right;
            }
            else{
                return root;
            }
        }
        if(parent==null){
            return temp;
        }
        if(parent.key>key){
            parent.left=temp;
        }
        else{
            parent.right=temp;
        }
        return root;
    }

    public Node delete(Node root,int key){
        if(root==null){
            return null;
        }
        if(root.key>key){
            root.left=delete(root.left,key);
        }
        else if(root.key<key){
            root.right=delete(root.right,key);
        }
        else{
            if(root.left==null){
                return root.right;
            }
            else if(root.right==null){
                return root.left;
            }
            else{
                Node succ=getSucc(root);
                root.key=succ.key;
                root.right=delete(root.right,succ.key);
            }
        }
        return root;
    }
    Node getSucc(Node root){
        Node curr=root.right;
        if(curr!=null && curr.left!=null){
            curr=curr.left;
        }
        return curr;
    }
    //returns the node whose value is closest smaller or equal to key
    public Node getFloor(Node root, int key){
        Node res=null;
        Node curr=root;
        while(curr!=null){
            if(curr.key==key){
                return curr;
            }
            else if(curr.key>key){
                curr=curr.left;
            }
            else{
                res=curr;
                curr=curr.right;
            }
        }
        return res;
    }

    public Node getCeil(Node root,int key){
        Node res=null;
        Node curr=root;
        while(curr!=null){
            if(curr.key==key){
                return curr;
            }
            else if(curr.key>key){
                res=curr;
                curr=curr.left;
            }
            else{
                curr=curr.right;
            }
        }
        return res;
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