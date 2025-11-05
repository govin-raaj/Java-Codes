public class LCS {
    //Longest common sub sequence
    public static int lcsRecurrsion(String str1, String str2, int n, int m){
        if(n==0 || m==0){
            return 0;
        }

        if(str1.charAt(n-1) == str2.charAt(m-1)){
            return lcsRecurrsion(str1, str2, n-1, m-1) +1;
        }
        else{
            int ans1=lcsRecurrsion(str1, str2, n-1, m);
            int ans2=lcsRecurrsion(str1, str2, n, m-1);
            return Math.max(ans1, ans2);
        }
        
    }

    //memoization
    public static int lcs2(int n, int m, String str1, String str2 , int dp[][]){
        if(n==0 || m==0){
            return 0;
        }

        if(dp[n][m]!=-1){
            return dp[n][m];
        }

        if(str1.charAt(n-1) == str2.charAt(m-1)){
            return dp[n][m]=lcs2(n-1, m-1, str1, str2, dp)+1;
        }else{
            int ans1=lcs2(n-1, m, str1, str2, dp);
            int ans2=lcs2(n, m-1, str1, str2, dp);
            return dp[n][m]=Math.max(ans1, ans2);
        }
    }


    //Tabulation
    public static int lcsTab(String str1, String str2, int n , int m){

        int dp[][]=new int[n+1][m+1];
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                if(i==0 || j==0){
                    dp[i][j]=0;
                }
            }
        }

        for(int i=1;i<n+1;i++){
            for(int j=1;j<m+1;j++){
                if(str1.charAt(i-1)==str2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1]+1;
                }
                else{
                    int ans1=dp[i][j-1];
                    int ans2=dp[i-1][j];
                    dp[i][j]=Math.max(ans1, ans2);
                }
            }
        }
        print(dp);
        return dp[n][m];

    }

    public static void print(int dp[][]){
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                System.out.print(dp[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }


    //Longest common substring
    public static int LcSubString(String str1, String str2, int n, int m){
       int dp[][]=new int[n+1][m+1];
        int ans=0;//bcs ans can be anywhere in the matrics

       for(int i=1;i<n+1;i++){
        for(int j=1;j<m+1;j++){
            if(str1.charAt(i-1)== str2.charAt(j-1)){
                dp[i][j]=dp[i-1][j-1]+1;
                ans=Math.max(ans, dp[i][j]);
            }
            else{
                dp[i][j]=0;
            }
        }
       }
       return ans;
    }
    


    public static void main(String[] args) {
        String str1="abcdefg";
        String str2="abceg";
        
        System.out.println(lcsRecurrsion(str1, str2, 7, 5));

        int n=str1.length();
        int m=str2.length();

        int dp[][]=new int[n+1][m+1];

        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                dp[i][j]=-1;
            }
        }
        System.out.println(lcs2(n, m, str1, str2, dp));

        System.out.println(lcsTab(str1, str2, n, m));

        System.out.println(LcSubString(str1, str2, n, m));
    }
}
