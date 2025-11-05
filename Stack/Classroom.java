package Stack;

import java.util.Stack;

public class Classroom {
    //valid parentheses problem
    public static boolean isValidParenthesis(String str){//O(n)
        Stack<Character>s=new Stack<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='(' || ch=='{' || ch=='['){
                s.push(ch);
            }else{
                if(s.isEmpty()){
                    return false;
                }
                if((s.peek()=='(' && ch==')') ||
                    (s.peek()=='{' && ch=='}') ||
                    (s.peek()=='[' && ch==']')
                ){
                    s.pop();
                }else{
                    return false;
                }
            }
        }
        if(s.isEmpty()){
            return true;
        }
        else{
            return false;
        }
    }

    //Duplicate parentheses problem
    public static boolean isDuplicate(String str){//O(n)
        Stack<Character> s=new Stack<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);

            //closing condition
            int count=0;
            if(ch==')'){
                while (s.peek()!='(') {
                    s.pop();
                    count++;
                }
                if (count<1) {
                    return true;
                }else{
                    s.pop();
                }
            }else{
                s.push(ch);
            }
        }
        return false;
    }

    //Max Area in histogram problem
    public static void maxArea(int arr[]){ //O(n)
        int maxarea=0;
        int nsl[]=new int[arr.length];
        int nsr[]=new int[arr.length];

        //Next smaller right
        Stack<Integer> s=new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            
            while(!s.isEmpty()&&arr[s.peek()]>=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsr[i]=arr.length;
            }
            else{
                nsr[i]=s.peek();
            }
            s.push(i);
        }

        //Next smaller left
        s=new Stack<>();
        for(int i=0;i<arr.length;i++){
            
            while(!s.isEmpty()&& arr[s.peek()]>=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsl[i]=-1;
            }
            else{
                nsl[i]=s.peek();
            }
            s.push(i);
        }
        //curr Area
        for(int i=0;i<arr.length;i++){
            int height=arr[i];
            int width=nsr[i]-nsl[i]-1;
            int currArea=height*width;
            maxarea=Math.max(maxarea, currArea);
        }
        System.out.println("Max area in histogram is "+maxarea);
    }

    public static void main(String[] args) {

        // String str="(((a+b)+c))";
        // System.out.println(isDuplicate(str));
        int arr[]={2,1,5,6,2,3};
        maxArea(arr);


        //next greater in right
        //O(n)
        // int arr[]={6,8,0,1,3};
        // Stack<Integer>s=new Stack<>();
        // int nextGreater[]=new int[arr.length];
        // for(int i=arr.length-1;i>=0;i--){
        //     while (!s.isEmpty() && arr[s.peek()]<=arr[i]) {
        //         s.pop();
        //     }
        //     if(s.isEmpty()){
        //         nextGreater[i]=-1;
        //     }
        //     else{
        //         nextGreater[i]=arr[s.peek()];
        //     }
        //     s.push(i);
        // }
        // for(int i=0;i<nextGreater.length;i++){
        //     System.out.print(nextGreater[i]+" ");
        // }    
    }
}

//next greater in left

// for(int i=0;i<arr.length;i++){
//     while (!s.isEmpty() && arr[s.peek()]<=arr[i]) {
//         s.pop();
//     }
//     if(s.isEmpty()){
//         nextGreater[i]=-1;
//     }
//     else{
//         nextGreater[i]=arr[s.peek()];
//     }
//     s.push(i);
// }
// for(int i=0;i<nextGreater.length;i++){
//     System.out.print(nextGreater[i]+" ");
// }    


//next smallest in left

// for(int i=0;i<arr.length;i++){
//     while (!s.isEmpty() && arr[s.peek()]>=arr[i]) {
//         s.pop();
//     }
//     if(s.isEmpty()){
//         nextGreater[i]=-1;
//     }
//     else{
//         nextGreater[i]=arr[s.peek()];
//     }
//     s.push(i);
// }
// for(int i=0;i<nextGreater.length;i++){
//     System.out.print(nextGreater[i]+" ");
// }   

//next smallest in right

// for(int i=arr.length-1;i>=0;i--){
//     while (!s.isEmpty() && arr[s.peek()]>=arr[i]) {
//         s.pop();
//     }
//     if(s.isEmpty()){
//         nextGreater[i]=-1;
//     }
//     else{
//         nextGreater[i]=arr[s.peek()];
//     }
//     s.push(i);
// }
// for(int i=0;i<nextGreater.length;i++){
//     System.out.print(nextGreater[i]+" ");
// }   