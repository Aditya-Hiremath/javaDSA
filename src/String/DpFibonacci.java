package String;

public class DpFibonacci {
    public static int fib(int n){
        if(n<=1)return n;
        return fib(n-1)+fib(n-2);
    }
    public static int fibWithDp(int n , int dp []){
        if(n<=1) return n;
        if(dp[n]!=-1) return dp[n];
        return dp[n] = fibWithDp(n-1,dp)+fibWithDp(n-2,dp);
    }

    public static int fibOptimal(int n){
        if(n<=1)return n;

        int prev2 = 0;
        int prev1 = 1;
        for(int i = 2 ; i<=n;i++){
            int cur = prev1+ prev2;
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
    public static void main(String args []){
//        System.out.println(fib(3));
        System.out.println(fibOptimal(3));
    }
}
