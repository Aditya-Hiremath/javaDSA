package String;

import java.util.Arrays;

public class longestCommonSubSeq {
    public static int f(int i,int j,String str1,String str2,int [] [] dp){
        if(i<0 || j<0)return 0;
        if(dp[i][j]!=-1)return dp[i][j];
        if(str1.charAt(i)== str2.charAt(j))return  dp[i][j]=1+f(i-1,j-1,str1,str2,dp);
        return dp[i][j] =  Math.max(f(i,j-1,str1,str2,dp),f(i-1,j,str1,str2,dp));
    }

    public static void main(String args[]){
        String str1 = "abc";
        String str2 = "bcd";
        int n = str1.length();
        int m = str2.length();
        int [] [] dp = new int[n][m];
        for (int[] row : dp) Arrays.fill(row,-1);
        System.out.println(f(n-1,m-1,str1,str2,dp));
    }
}
