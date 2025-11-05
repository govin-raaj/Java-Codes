package Queues;
import java.util.*;
public class Ques {
    static class Queue{
        static Stack<Integer> s1=new Stack<>();
        static Stack<Integer> s2=new Stack<>();

        public static boolean isEmpty(){
            return s1.isEmpty();
        }
        public static void add(int data){
            s1.push(data);
        }

        public static int remove(){
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            int rel=s2.pop();
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
            return rel;
        }
        public static int peek(){
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            int le=s2.peek();
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
            return le;
        }

        // public static boolean isEmpty(){
        //     return s1.isEmpty();
        // }
        // public static void add(int data){
        //     while(!s1.isEmpty()){
        //         s2.push(s1.pop());
        //     }
        //     s1.push(data);
        //     while (!s2.isEmpty()) {
        //         s1.push(s2.pop());
        //     }
        // }
        // public static int remove(){
        //     if(s1.isEmpty()){
        //         System.out.println("Empty queue");
        //         return-1;
        //     }
        //     return s1.pop();
        // }
        // public static int peek(){
        //     if(s1.isEmpty()){
        //         System.out.println("Empty queue");
        //         return-1;
        //     }
        //     return s1.peek();
        // }
    }
    public static void main(String[] args) {
        Queue q=new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}
