package Arrays.Medium;

public class Power {
    public static int BF(int x , int n){
        int ans =1;
        for(int i=0;i<n;i++){
            ans*=x;
        }
        return ans;
    }
    public static int Better(int x,int n){
        if(n==0)return 1;
        int half = Better(x,n/2);
        if(n%2==0){
            return half*half;
        }
        return x*half*half;
    }

    public static int Optimal(int x , int n){
        int ans=1;
        int binForm=n;
        while(binForm>0){
            if(binForm%2==1){
                ans*=x;
            }
            x*=x;
            binForm/=2;
        }
        return ans;
    }
    public static void main(String args []){
//        System.out.println(BF(2,5));
//        System.out.println(Better(2,5));
        System.out.println(Optimal(2,5));
    }
}
