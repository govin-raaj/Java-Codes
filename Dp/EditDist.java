public class EditDist {
    //EDIT DISTANCE PROBLEM
    public static int EditDis(String str1, String str2){
        int n=str1.length();
        int m=str2.length();
        int dp[][]=new int[n+1][m+1];

        for(int i=0;i<n+1;i++){
            for(int j=0;j<m+1;j++){
                if(i==0){
                    dp[i][j]=j;
                }
                if(j==0){
                    dp[i][j]=i;
                }
            }
        }

        for(int i=1;i<n+1;i++){
            for(int j=1;j<m+1;j++){
                if(str1.charAt(i-1)==str2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1];
                }
                else{
                    int add=dp[i][j-1]+1;
                    int del=dp[i-1][j]+1;
                    int rep=dp[i-1][j-1]+1;

                    dp[i][j]=Math.min(add,Math.min(del, rep));
                }
            }
        }

        return dp[n][m];
    }

    

    //only delete and insert is allowed 
    //count total no of insert and delete 
    public static int stringconversion(String str1,String str2){
        int n=str1.length();
        int m=str2.length();
        int dp[][]=new int[n+1][m+1];
        for(int i=0;i<n+1;i++){
            for(int j=0;j<m+1;j++){
                if(i==0 || j==0){
                    dp[i][j]=0;
                }
            }
        }

        for(int i=1;i<n+1;i++){
            for(int j=1;j<m+1;j++){
                if(str1.charAt(i-1)== str2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1]+1;
                }
                else{
                    int ans1=dp[i-1][j];
                    int ans2=dp[i][j-1];
                    dp[i][j]=Math.max(ans1, ans2);
                }
            }
        }
        int lcs=dp[n][m];

        int del=str1.length()-lcs;
        int insert=str2.length()-lcs;
        
        return del+insert;
        
    }
    
    public static void main(String[] args) {
        String str1="intention";
        String str2="execution";
        
        System.out.println(EditDis(str1, str2));

        String s="abcdef";
        String s2="aceg";
        System.out.println(stringconversion(s, s2));
        System.out.println(stringconversion(str1, str2));
    }
}
