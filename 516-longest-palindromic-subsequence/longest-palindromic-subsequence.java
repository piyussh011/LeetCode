class Solution {
    public int longestPalindromeSubseq(String s) {
        StringBuilder rev=new StringBuilder();
        for(int i=s.length()-1;i>=0;i--){
              rev.append(s.charAt(i));
        }
        int[][] dp=new int[s.length()][s.length()];
        int n=s.length();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=-1;
            }
        } 
        return LCS(n-1,n-1,s,rev.toString(),dp);
    }
    private static int LCS(int i,int j,String a,String b,int[][] dp){
        if(i<0|| j<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        if(a.charAt(i)==b.charAt(j)) return dp[i][j]=1+LCS(i-1,j-1,a,b,dp);
        else return dp[i][j]=Math.max(LCS(i-1,j,a,b,dp),LCS(i,j-1,a,b,dp));
    }
}