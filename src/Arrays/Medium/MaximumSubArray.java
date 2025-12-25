package Arrays.Medium;

import java.util.Arrays;

public class MaximumSubArray {
    public static int BF(int arr []){
        int max = Integer.MIN_VALUE;
        int idxMin=-1;
        int idxMax=-1;
        for(int i=0;i<arr.length;i++){

            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
                if(sum>max){
                    max=sum;
                    idxMin=i;
                    idxMax=j;
                }
            }
        }
        System.out.println("from index "+ idxMin+" to "+idxMax);
        return max;
    }
    //Kadane's Algo
    public static int Optimal(int arr []){
        int sum=0;
        int idxM=-1;
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(sum>max){
                max=sum;
                idxM=i;
            }
            if(sum<0)sum=0;
        }
        int max1=max;
        int i = idxM;

        while(max1>0 && i>=0){
            max1-=arr[i];
            i--;
        }
        i++;
        System.out.println("from "+i+" to "+idxM);
        return  max;
    }

    public static void main(String args [] ){
        int arr [] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
//        System.out.println(BF(arr));
        System.out.println(Optimal(arr));
    }
}
