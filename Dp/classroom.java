package Dp;

import java.util.Arrays;

public class classroom {

    public static int fibonaci(int n , int dp[]){//O(n) memoization
        if(n==0 || n==1){
            return n;
        }
        if(dp[n]!=0){
            return dp[n];
        }
        dp[n]=fibonaci(n-1, dp)+ fibonaci(n-2, dp);

        return dp[n];
    }
    public static int fib2(int n , int dp[]){// tabulation
        
        dp[1]=1;

        for(int i=2;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }

        return dp[n];
    }
    

    //climbing Stairs- 1 or 2 stairs at a time 
    public static int countways(int n, int dp[]){
        if(n==0){
            return 1;
        }
        if(n<0){
            return 0;
        }
        if(dp[n]!=-1){
            return dp[n];
        }

        dp[n]=countways(n-1, dp)+ countways(n-2, dp);
        return dp[n];
    }
    public static void main(String[] args) {
     
        int n=3;
        int dp[]=new int[n+1];
        Arrays.fill(dp, -1);
        System.err.println(countways(n, dp));
    }
}
