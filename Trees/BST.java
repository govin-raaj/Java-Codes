package Trees;

import java.util.ArrayList;

public class BST {
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
            this.left=this.right=null;
        }
    }
static class Info{
    boolean isBst;
    int size;
    int min;
    int max;
    public Info(boolean isBst,int size,int min,int max){
        this.isBst=isBst;
        this.size=size;
        this.min=min;
        this.max=max;
    }
}
public static int maxbst=0;

    public static Info largestBst(Node root){
        if(root==null){
            return new Info(true, 0, Integer.MAX_VALUE,Integer.MIN_VALUE);
        }
        Info leftInfo=largestBst(root.left);
        Info rightInfo=largestBst(root.right);
        int size=leftInfo.size+rightInfo.size+1;
        int min=Math.min(root.data,Math.min(leftInfo.min, rightInfo.min));
        int max=Math.max(root.data,Math.max(leftInfo.max, rightInfo.max));

        if(root.data<=leftInfo.max || root.data>=rightInfo.min){
            return new Info(false, size, min, max);
        }
        if(leftInfo.isBst && rightInfo.isBst){
            maxbst=Math.max(maxbst, size);
            return new Info(true, size, min, max);
        }
        return new Info(false, size, min, max);
    }

    public static Node insert(Node root,int val){
        if(root==null){
            root=new Node(val);
            return root;
        }
        if(root.data>val){
            root.left=insert(root.left, val);
        }
        else{
            root.right=insert(root.right, val);
        }
        return root;
    }

    public static void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }

    public static boolean search(Node root,int key){
        if(root==null){
            return false;
        }
        if(root.data==key){
            return true;
        }
        if(root.data>key){
            return search(root.left, key);
        }
        else{
            return search(root.right, key);
        }
    }

    public static Node delete(Node root,int val){
        if(root.data<val){
            root.right=delete(root.right, val);
        }
        else if(root.data>val){
            root.left=delete(root.left, val);
        }
        else{
            //case1-leaf node
            if(root.right==null && root.left==null){
                return null;
            }
            //case 2 single child
            if(root.right==null){
                return root.left;
            }
            else if(root.left==null){
                return root.right;
            }

            //case3 two children
            Node IS=findInOrderSuccessor( root.right);
            root.data=IS.data;
            root.right=delete(root.right, IS.data);
        }
        return root;
    }
    public static Node findInOrderSuccessor(Node root){
        while(root.left!=null){
            root=root.left;
        }
        return root;
    }   

    public static Node createMirror(Node root){
        if(root==null){
            return null;
        }
        Node leftsubtree=createMirror(root.left);
        Node rightsubtree=createMirror(root.right);
        root.left=rightsubtree;
        root.right=leftsubtree;
        return root;
    }
    //print in range 
    //root to leaf path
    //validate a BST

    public static Node createBst(int arr[], int st,int end){
        if(st>end){
            return null;
        }
        int mid=(st+end)/2;
        Node root=new Node(arr[mid]);
        root.left=createBst(arr, st, mid-1);
        root.right=createBst(arr, mid+1, end);
        return root;
    }

    public static Node balanceBst(Node root){
        ArrayList<Integer> inorder=new ArrayList<>();
        getInorder(inorder,root);
        root=createBst2(inorder, 0, inorder.size()-1);
        return root;
    }
    public static Node createBst2(ArrayList<Integer> inorder, int st,int end){
        if(st>end){
            return null;
        }
        int mid=(st+end)/2;
        Node root=new Node(inorder.get(mid));
        root.left=createBst2(inorder, st, mid-1);
        root.right=createBst2(inorder, mid+1, end);
        return root;
    }
    public static void getInorder(ArrayList<Integer>inorder,Node root){
        if(root==null){
            return ;
        }
        getInorder(inorder, root.left);
        inorder.add(root.data);
        getInorder(inorder, root.right);
    }

    public static Node mergeBst(Node root1,Node root2){
        ArrayList<Integer> inr1=new ArrayList<>();
        getInorder(inr1, root1);
        ArrayList<Integer> inr2=new ArrayList<>();
        getInorder(inr2, root2);

        ArrayList<Integer>finaList=new ArrayList<>();
        int i=0,j=0;
        while (i<inr1.size() && j<inr2.size()) {
            if(inr1.get(i)<=inr2.get(j)){
                finaList.add(inr1.get(i));
                i++;
            }else{
                finaList.add(inr2.get(j));
                j++;
            }
        }
        while (i<inr1.size()) {
            finaList.add(inr1.get(i));
            i++;
        }
        while (j<inr2.size()) {
            finaList.add(inr2.get(j));
            j++;
        }
        return createBst2(finaList, 0, finaList.size()-1);
    }

    public static void main(String[] args) {
        //int values[]={8,5,3,1,4,6,10,11,14};
        // int values[]={1,2,3,4,5,6,7};
        // Node root=null;
        // for(int i=0;i<values.length;i++){
        //     root=insert(root,values[i]);
        // }
        //System.out.println(search(root, 7));
        // inorder(root);
        // delete(root, 6);
        // System.out.println();
        // inorder(root);
        // createMirror(root);
        // System.out.println();
        // inorder(root);

        
        // Node root=createBst(values, 0, values.length-1);
        // inorder(root);
        // inorder(root);
        // balanceBst(root);
        // System.out.println();
        // inorder(root);
        // Info info=largestBst(root);
        // System.out.println("largest bst= "+maxbst);

        Node root1=new Node(2);
        root1.left=new Node(1);
        root1.right=new Node(4);

        Node root2=new Node(9);
        root2.left=new Node(3);
        root2.right=new Node(12);
        Node root=mergeBst(root1, root2);
        inorder(root);
    }
}
