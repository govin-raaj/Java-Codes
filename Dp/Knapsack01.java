package Dp;

public class Knapsack01 {
    //recursion
    public static int Knapsackrec(int val[],int wt[], int W,int n ){
        if(W==0 || n==0){
            return 0;
        }
        if(wt[n-1]<=W){
            int ans1=val[n-1]+Knapsackrec(val,wt,W-wt[n-1],n-1);
            int ans2= Knapsackrec(val, wt, W, n-1);
            return Math.max(ans1, ans2);
        }
        else {
            return Knapsackrec(val, wt, W, n-1);
        }

    }

    //O(n*w)
    public static int knapsackmemo(int val[],int wt[],int W,int n, int dp[][]){
        if(W==0||n==0){
            return 0;
        }
        if(dp[n][W]!=-1){
            return dp[n][W];
        }
        if(wt[n-1]<=W){
            int ans1=val[n-1]+knapsackmemo(val, wt, W-wt[n-1], n-1,dp);
            int ans2=knapsackmemo(val, wt, W, n-1, dp);
            dp[n][W]=Math.max(ans1, ans2);
            return dp[n][W];
        }
        else{
            dp[n][W]=knapsackmemo(val, wt, W, n-1, dp);
            return dp[n][W];
        }
    }


    public static int knapsackTab(int val[],int wt[],int W){
        int n=val.length;
        int dp[][]=new int[n+1][W+1];
        
        for(int i=0;i<dp.length;i++){
            dp[i][0]=0;
        }
        for(int j=0;j<dp[0].length;j++){
            dp[0][j]=0;
        }

        for(int i=1;i<n+1;i++){
            for(int j=1;j<W+1;j++){
                int v=val[i-1];
                int w=wt[i-1];
                if(w<=j){
                    int incprofit=v+ dp[i-1][j-w];
                    int excprofit=dp[i-1][j];
                    dp[i][j]= Math.max(incprofit, excprofit);
                }
                else{
                    int excprofit=dp[i-1][j];
                    dp[i][j]=excprofit;
                }
            }
        }
        return dp[n][W];
    }
    
    public static void main(String[] args) {
        int val[]={15,14,10,45,30};
        int wt[]={2,5,1,3,4};
        int W=7;
        int dp[][]=new int[wt.length+1][W+1];
        for(int i=0;i<dp.length;i++){
            for(int j=1;j<dp[0].length;j++){
                dp[i][j]=-1;
            }
        }
        System.out.println(Knapsackrec(val, wt, W, val.length));
        System.out.println(knapsackmemo(val, wt, W, val.length, dp));

        System.out.println(knapsackTab(val, wt, W));
    }

}
