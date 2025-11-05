package Heaps;

import java.util.ArrayList;

public class Heap {
    static class Heaps{
        ArrayList<Integer> arr=new ArrayList<>();
        public void add(int data){
            arr.add(data);
            int child=arr.size()-1;
            int par=(child-1)/2;
            while (arr.get(child) < arr.get(par)) {//O(logn)
                int temp=arr.get(child);
                arr.set(child,arr.get(par));
                arr.set(par, temp);

                child=par;
                par=(child-1)/2;
            }
        }
        public int peek(){
            return arr.get(0);
        }

        private void heapify(int i){//O(logn)
            int left=2*i+1;
            int right=2*i+2;
            int minidx=i;
            if(left < arr.size() && arr.get(minidx) > arr.get(left)){
                minidx=left;
            }
            if(right < arr.size() && arr.get(minidx) > arr.get(right) ){
                minidx=right;
            }
            if(minidx!=i){
                int temp=arr.get(i);
                arr.set(i,arr.get(minidx));
                arr.set(minidx,temp);
                heapify(minidx);
            }
        }

        public int remove(){
            int data=arr.get(0);
            //step1 swap 1st and last
            int temp=arr.get(0);

            arr.set(0,arr.get(arr.size()-1));
            arr.set(arr.size()-1,temp);
            //step2 remove last
            arr.remove(arr.size()-1);
            //step3 heapify
            heapify(0);
            return data;
        }

        public boolean isEmpty(){
            return arr.size()==0;
        }
    }

    public static void heapsort(int arr[]){
        //max heap
        int n=arr.length;
        for(int i=n/2;i>=0;i--){//O(nlogn)
            heapify(arr,i,n);
        }
        for(int i=n-1;i>0;i--){
            int temp=arr[0];
            arr[0]=arr[i];
            arr[i]=temp;
            heapify(arr,0,i);
        }
    }
    public static void heapify(int arr[],int i,int size){//O(logn)
        int left=2*i+1;
        int right=2*i+2;
        int maxidx=i;
        if(left < size && arr[left] > arr[maxidx]){
            maxidx=left;
        }
        if(right < size && arr[right] > arr[maxidx] ){
            maxidx=right;
        }
        if(maxidx!=i){
            int temp=arr[i];
            arr[i]=arr[maxidx];
            arr[maxidx]=temp;
            heapify(arr,maxidx,size);
        }
    }


    public static void main(String[] args) {
        // Heaps h1=new Heaps();
        // h1.add(5);
        // h1.add(6);
        // h1.add(2);
        // h1.add(9);
        // while (!h1.isEmpty()) {
        //     System.out.println(h1.peek());
        //     h1.remove();
        // }

        int arr[]={1,2,5,4,3};
        heapsort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
    }
}

//Ques-> Nearby cars
//q2-> connect n ropes with max cost
//q3-> weakest soldier
//q3-> sliding window maximum
