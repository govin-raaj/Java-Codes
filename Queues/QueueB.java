package Queues;
//circular queue
// public class QueueB {
    
//     static class Queue{
//         static int arr[];
//         static int size;
//         static int rear;
//         static int front;
//         Queue(int s){
//             arr=new int[s];
//             size=s;
//             rear=-1;
//             front=-1;
//         }

//     public static boolean isEmpty(){
//         return rear==-1;
//     }
//     public static boolean isFull(){
//         return (rear+1)% size ==front;
//     }
//     public static void add(int data){
//         if(isFull()){
//             System.out.println("Queue is full");
//             return;
//         }
//         if(front==-1){
//             front=0;
//         }
//         rear=(rear+1)% size;
//         arr[rear]=data;
//     }

//     public static int remove(){
//         if(rear==-1){
//             System.out.println("Queue is empty");
//             return-1;
//         }
//         int result=arr[front];
//         if(rear==front){
//             rear=front=-1;
//         }else{
//             front=(front+1)%size;
//         }
//         return result;
//     }
//     public static int peek(){
//         if(rear==-1){
//             System.out.println("Queue is empty");
//             return-1;
//         }
//         return arr[front];
//     }
//     }

//     public static void main(String[] args) {
//         Queue q= new Queue(5);

//         q.add(1);
//         q.add(2);
//         while(!q.isEmpty()){
//             System.out.println(q.peek());
//             q.remove();
//         }
//     }
// }

public class QueueB {
    static class Node {
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static class Queue {
        static Node head=null;
        static Node tail=null;
        
        public static boolean isEmpty(){
            return head==null && tail==null;
        }
        public static void add(int data){
            Node newNode=new Node(data);
            if(head==null){
                head=tail=newNode;
                return;
            }
            tail.next=newNode;
            tail=newNode;
        }
        public static int remove(){
            if(isEmpty()){
                System.out.println("empty queue");
                return-1;
            }
            int front=head.data;
            if(head==tail){
                tail=head=null;
            }
            else{
                head=head.next;
            }
            return front;
        }
        public static int peek(){
            if(isEmpty()){
                System.out.println("empty queue");
                return-1;
            }
            return head.data;
        }
    }
    public static void main(String[] args) {
                Queue q= new Queue();
                //Queue<Integer> q=new LinkedList<>();//ArrayDeque
                q.add(1);
                q.add(2);
                q.add(3);
                while(!q.isEmpty()){
                    System.out.println(q.peek());
                    q.remove();
                }
            }
    
}