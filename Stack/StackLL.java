package Stack;

public class StackLL {
    static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static class Stack{
        static Node head=null;
        public static boolean isEmpty(){
            return head==null;
        }
        public static void push(int data){
            Node newnode=new Node(data);
            if(isEmpty()){
                head=newnode;
                return;
            }
            newnode.next=head;
            head=newnode;
        }
        public static int pop(){
            if(isEmpty()){
                return-1;
            }
            int top=head.data;
            head=head.next;
            return top;
        }
        public static int peek(){
            if(isEmpty()){
                return -1;
            }
            return head.data;
        }
    }




    public static void main(String[] args) {
        //Stack s=new Stack();
        Stack.push(1);
        Stack.push(2);
        Stack.push(5);
        while(!Stack.isEmpty()){
            System.err.println(Stack.peek());
            Stack.pop();
        }
        System.out.println(Stack.peek());
    }
}
