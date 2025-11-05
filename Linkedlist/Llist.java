public class Llist {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;


    //Floy's cycle finding method
    public static boolean isCycle(){
        Node slow=head;
        Node fast=head;
        while(fast.next!=null && fast!=null){
            slow=slow.next;
            fast=fast.next.next;
            if (slow==fast){
                return true;
            }
        }
        return false;
    }


    public static void removecycle(){
        //detect cycle
        Node slow=head;
        Node fast=head;
        boolean cycle=false;
        while (fast!=null && fast.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                cycle=true;
                break;
            }
        }
        if (cycle==false){
            return;
        }
        //find meeting point
        slow=head;
        Node prev=null;
        while(slow!=fast){
            prev=fast;
            slow=slow.next;
            fast=fast.next;
        }
        //remove cycle
        prev.next=null;
    }



    private Node getmid(Node head){
        Node slow=head;
        Node fast=head.next;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next;

        }
        return slow;//mid
    }

    private Node merge(Node head1, Node head2){
        Node mergedLL=new Node(-1);
        Node temp=mergedLL;
        while (head1!=null && head2!=null) {
            if(head1.data<=head2.data){
                temp.next=head1;
                head1=head1.next;
                temp=temp.next;
            }else{
                temp.next=head2;
                head2=head2.next;
                temp=temp.next;
            }
        }
        while(head1!=null){
            temp.next=head1;
            head1=head1.next;
            temp=temp.next;
        }
        while (head2!=null) {
            temp.next=head2;
            head2=head2.next;
            temp=temp.next;
        }
        return mergedLL.next;
        }
        
    public Node mergesort(Node head){
        if(head==null || head.next==null){
            return head;
        }
        //find mid
        Node mid=getmid(head);
        //left and right MS
        Node rightH=mid.next;
        mid.next=null;
        Node newLeft=mergesort(head);
        Node newRight=mergesort(rightH);
        //merge
        return merge(newLeft,newRight);
    }

    public void print(){
        if(head==null){
            System.out.println("LL is empty");
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data + " -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public void zigZag(){
        //find mid
        Node slow=head;
        Node fast=head.next;
        while (fast!=null && fast.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
        }
        Node mid=slow;

        //reverse 2nd half
        Node curr=mid.next;
        mid.next=null;
        Node prev=null;
        Node next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        Node leftH=head;
        Node rightH=prev;
        Node nextL,nextR;

        while(leftH!=null &&rightH!=null){
            nextL=leftH.next;
            leftH.next=rightH;
            nextR=rightH.next;
            rightH.next=nextL;

            rightH=nextR;
            leftH=nextL;

        }
    }
    public static void main(String args[]){
        Llist ll=new Llist();
        head=new Node(1);
        head.next=new Node(2);
        head.next.next=new Node(3);
        head.next.next.next=new Node(4);
        head.next.next.next.next=new Node(5);
        ll.print();
        //ll.head=ll.mergesort(ll.head);
        ll.zigZag();
        ll.print();
    }
    
}
