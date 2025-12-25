package Arrays.Medium;

public class maxProfit {
    public static int BF(int arr []){
        int maxProfit=0;

        for(int i=arr.length-1;i>0;i--){
            for(int j=i-1;j>=0;j--){
                if(arr[i]>arr[j] && arr[i]-arr[j]>maxProfit){
                    maxProfit=arr[i]-arr[j];
                }
            }
        }
        return maxProfit;
    }
    public static int Optimal(int arr []){
        int maxProfit=0;
        int bestBuy=arr[0];
        for(int i = 1;i<arr.length;i++){
            if(arr[i]>bestBuy){
                maxProfit=Math.max(maxProfit,arr[i]-bestBuy);
            }
            bestBuy=Math.min(arr[i],bestBuy);
        }
        return maxProfit;
    }
    public static void main(String args []){
        int arr [] = {7,1,5,3,6,4};
//        System.out.println(BF(arr));
        System.out.println(Optimal(arr));
    }
}
