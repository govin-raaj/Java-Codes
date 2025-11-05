public class  Subsets{
    public static void sbsets(String str,String ans,int i){
        if(i==str.length()){
            if(ans.length()==0){
                System.out.println("null");
            }
            else{
                System.out.println(ans);
            }
            return;
        }

        sbsets(str, ans+str.charAt(i), i+1);//if yes
        sbsets(str, ans, i+1);//if no
    }
    public static void main(String args[]){
        String str="abc";
        sbsets(str, "", 0);

}
}