public class Practice {
    int value=10;
    public static void callbyvalue(int x){
        x=100;
    }
    public static void callbyreference(Practice x){
        x.value=120;
    }
    public static void main(String args[]){
        int x=20;
        Practice var= new Practice();
        System.out.println(x);
        callbyvalue(x);
        System.out.println("after fnc call"+" "+x);
        System.out.println("before reference "+var.value);
        callbyreference(var);
        System.out.println("after reference "+var.value);
}
}