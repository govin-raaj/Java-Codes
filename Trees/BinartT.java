package Trees;
import java.util.*;

import org.w3c.dom.Node;
public class BinartT {
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }

    static class BinaryTree{
        static int idx=-1;
        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }
            Node newnode=new Node(nodes[idx]);
            newnode.left=buildTree(nodes);
            newnode.right=buildTree(nodes);
            return newnode;
        }

        public static void preorder(Node root){
            if(root==null){
                //System.out.print("-1");
                return;
            }
            System.out.print(root.data+" ");
            preorder(root.left);
            preorder(root.right);
            
        }
        public static void inorder(Node root){
            if(root==null){
                return;
            }
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);    
        }
        public static void postorder(Node root){
            if(root==null){
                return;
            }
            postorder(root.left);
            postorder(root.right);   
            System.out.print(root.data+" "); 
        }

        public static void lvlOrder(Node root){
            Queue<Node> q=new LinkedList<>();
            q.add(root);
            q.add(null);
            while (!q.isEmpty()) {
                Node currnode=q.remove();
                if(currnode==null){
                    System.out.println();
                    if(q.isEmpty()){
                        break;
                    }else{
                        q.add(null);
                    }
                }else{
                    System.out.print(currnode.data+" ");
                    if(currnode.left!=null){
                        q.add(currnode.left);
                    }
                    if(currnode.right!=null){
                        q.add(currnode.right);
                    }
                }
            }
        }

        public static int height(Node root){
            if(root==null){
                return 0;
            }
            int lh=height(root.left);
            int rh=height(root.right);
            return Math.max(lh, rh)+1;
        }

        public static int countNodes(Node root){
            if(root==null){
                return 0;
            }
            int lcount=countNodes(root.left);
            int rcount=countNodes(root.right);
            return lcount+rcount+1;
        }

        public static int sumOfNodes(Node root){
            if(root==null){
                return 0;
            }
            int lsum=sumOfNodes(root.left);
            int rsum=sumOfNodes(root.right);
            return lsum+rsum+root.data;
        }

        public static int diameter2(Node root){//O(n^2)
            if(root==null){
                return 0;
            }
            int leftdia=diameter2(root.left);
            int rightdia=diameter2(root.right);
            int lheight=height(root.left);
            int rheight=height(root.right);
            int selfdia=lheight+rheight+1;
            return Math.max(selfdia,Math.max(rheight, lheight));
        }


        static class Info{
            int diam;
            int ht;
            public Info(int diam,int ht){
                this.diam=diam;
                this.ht=ht;
            }
        }
        public static Info diameter(Node root){//O(n)
            if(root==null){
                return new Info(0,0);
            }
            Info left=diameter(root.left);
            Info right=diameter(root.right);
            int dia=Math.max(Math.min(left.diam,right.diam),left.ht+right.ht+1);
            int ht=Math.max(left.ht,right.ht)+1;
            return new Info(dia, ht);
        }
    }
    public static boolean isIdentical(Node node,Node subrNode){
        if(node==null && subrNode==null){
            return true;
        }else if(node==null || subrNode==null ||node.data!=subrNode.data){
            return false;
        }
        if(!isIdentical(node.left, subrNode.left)){
            return false;
        }
        if(!isIdentical(node.right, subrNode.right)){
            return false;
        }
        return true;
    }
    public static boolean isSubTree(Node root, Node subroot){
        if(root==null){
            return false;
        }
        if(root.data==subroot.data){
            if(isIdentical(root,subroot)){
                return true;
            }
        }
        return isSubTree(root.left, subroot) || isSubTree(root.right, subroot);
    }


    static class Info2{
        Node node;
        int hd;
        public Info2(Node node , int hd){
            this.hd=hd;
            this.node=node;
        }
    }
    public static void topView(Node node){
        Queue<Info2>q=new LinkedList<>();
        HashMap<Integer,Node>map=new HashMap<>();
        int min=0,max=0;
        q.add(new Info2(node, 0));
        q.add(null);
        while (!q.isEmpty()) {
            Info2 curr=q.remove();
            if(curr==null){
                if(q.isEmpty()){
                    break;
                }
                else{q.add(null);}
            }else{
                if(!map.containsKey(curr.hd)){
                    map.put(curr.hd, curr.node);
                }
                if(curr.node.left!=null){
                    q.add(new Info2(curr.node.left, curr.hd-1));
                    min=Math.min(min,curr.hd-1);
                }
                if(curr.node.right!=null){
                    q.add(new Info2(curr.node.right, curr.hd+1));
                    max=Math.max(max,curr.hd+1);
                }
            }
        }
        for(int i=min;i<=max;i++){
            System.out.print(map.get(i).data+" ");
        }
        System.out.println();
    }


    public static void klevel(Node root,int level,int k){//O(n)
        if(root==null){
           // System.out.println("null");
            return;
        }
        if(level==k){
            System.out.print(root.data+" ");
            return;
        }
        klevel(root.left, level+1, k);
        klevel(root.right, level+1, k);
    }
    
    //lowest common ancestor
    public static Node lca(Node root,int n1,int n2){//O(n)
        ArrayList<Node> path1=new ArrayList<>();
        ArrayList<Node> path2=new ArrayList<>();
        getpath(root,n1,path1);
        getpath(root,n2,path2);
        int i=0;
        for(;i<path1.size() && i<path2.size(); i++){
            if(path1.get(i)!=path2.get(i)){
                break;
            }
        }
        Node lca=path1.get(i-1);
        return lca;
    }
    public static boolean getpath(Node root, int n, ArrayList<Node> path){
        if(root==null){
            return false;
        }
        path.add(root);
        if(root.data==n){
            return true;
        }
        boolean foundleft=getpath(root.left, n, path);
        boolean foundright=getpath(root.right, n, path);
        if (foundright|| foundleft) {
            return true;
        }
        path.remove(path.size()-1);
        return false;
    }

    public static Node lca2(Node root,int n1,int n2){//O(n)
        if(root==null || root.data==n1 || root.data==n2){
            return root;
        }
        Node leftLca=lca2(root.left, n1, n2);
        Node rightlca=lca2(root.right, n1, n2);
        if(leftLca==null){
            return rightlca;
        }
        if(rightlca==null){
            return leftLca;
        }
        return root;
    }

    public static int lcaDist(Node root,int n){
        if(root==null){
            return-1;
        }
        if(root.data==n){
            return 0;
        }
        int leftDist=lcaDist(root.left, n);
        int rightDist=lcaDist(root.right, n);

        if(rightDist==-1 && leftDist==-1){
            return -1;
        }else if(rightDist==-1){
            return leftDist+1;
        }else{
            return rightDist+1;
        }
    }
    public static int minDist(Node root,int n1,int n2){
        Node lca=lca2(root, n1, n2);
        int dist1=lcaDist(root, n1);
        int dist2=lcaDist(root, n2);
        return dist1+dist2;
    }

    public static int KAncestor(Node root, int n, int k){
        if(root==null){
            return -1;
        }
        if(root.data==n){
            return 0;
        }
        int leftd=KAncestor(root.left,n,k);
        int rightd=KAncestor(root.right,n,k);
        if(leftd==-1 && rightd==-1){
            return -1;
        }
        int max=Math.max(leftd, rightd);
        if(max+1==k){
            System.out.println(root.data);
        }
        return max+1;
    }

    public static int transform(Node root){
        if(root==null){
            return 0;
        }
        int leftchild=transform(root.left);
        int rightchild=transform(root.right);
        int data=root.data;
        int newleft=root.left==null?0:root.left.data;
        int newright=root.right==null?0:root.right.data;
        root.data=leftchild + newleft + newright + rightchild;
        return data;
    }
    public static void preorder2(Node root){
        if(root==null){
            return;
        }
        System.err.print(root.data+" ");
        preorder2(root.left);
        preorder2(root.right);
    }

    public static void main(String[] args) {
        // int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        // BinaryTree tree=new BinaryTree();
        // Node root=tree.buildTree(nodes);
        // System.out.println(root.data);
        // tree.preorder(root);
        // System.out.println();
        // tree.inorder(root);
        // System.out.println();
        // tree.postorder(root);
        // System.out.println();
        // tree.lvlOrder(root);
        // System.out.println("height of tree = "+tree.height(root));
        // System.out.println(tree.countNodes(root));
        // System.out.println(tree.sumOfNodes(root));
        // System.err.println(tree.diameter(root).diam);

        /*
          1                          2
         / \                        / \
        2   3                      4   5
       / \ / \
       4 5 6 7
         */
        Node root=new Node(1);
        root.left=new Node(2);                          
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);

        Node subroot=new Node(2);
        subroot.left=new Node(4);
        subroot.right=new Node(5);

        // System.out.println(isSubTree(root, subroot));
        // topView(subroot);
        // klevel(root, 1, 2);
        // System.out.println();
        //System.out.println(minDist(root, 4, 3));
        // KAncestor(root, 7, 1);
        transform(root);
        preorder2(root);
    } 

}
