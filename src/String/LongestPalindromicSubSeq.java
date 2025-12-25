package String;

public class LongestPalindromicSubSeq {
    public int f(String s , int i , int j,int dp[][]){
        if(i>j)return 0;
        if(i == j) return 1;
        if(dp[i][j]!=-1)return dp[i][j];
        if(s.charAt(i)==s.charAt(j))return dp[i][j]=2 + f(s,i+1,j-1,dp);
        return dp[i][j]=Math.max(f(s,i+1,j,dp),f(s,i,j-1,dp));
    }
}
