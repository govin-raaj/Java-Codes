public class recursion {

    public static int optimisedpow(int n,int p){
        if(p==0){
            return 1;
        }
        int halfpow=optimisedpow(n,p/2);
        int halfpowsq=halfpow*halfpow;
        if(p%2!=0){
            return halfpowsq*n;
        }
        return halfpowsq;
    }

    public static void main(String args[]){
        System.out.println(optimisedpow(2,5));
    }
}