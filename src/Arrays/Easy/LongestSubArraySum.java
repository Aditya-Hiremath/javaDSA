package Arrays.Easy;

import java.util.HashMap;
import java.util.Map;

//Sliding window.
//subarray is contiguous sub array
public class LongestSubArraySum {
    public static int BF(int arr [] ,int K){
        int len=0;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
                if(sum==K && (j-i+1)>len){
                    len=j-i+1;
                }
            }
        }
        return len;
    }

    public static int BetterWithNegativeNum(int arr[],int K){
        Map<Integer,Integer> map = new HashMap<>();
        int maxLen=0;
        int prefixSum=0;
        for(int i=0;i<arr.length;i++){
            prefixSum+=arr[i];
            if(prefixSum==K){
                maxLen = Math.max(maxLen,i+1);
            }
            else if(map.containsKey(prefixSum-K)){
                maxLen=Math.max(maxLen,i-map.get(prefixSum-K));
            }

            map.putIfAbsent(prefixSum,i);
        }
        return maxLen;
    }

    public static int Optimal(int arr [] , int K){
        int right=0;
        int left =0;
        int len=0;
        int sum=0;
        while(right<arr.length){
            sum+=arr[right];
            while(sum>K && left<=right){
                sum-=arr[left++];
            }
            if(sum==K && (right-left+1)>len){
                len=right-left+1;
            }
            right++;
        }
        return len;
    }
    public static void main(String args []){
        int arr [] ={1,2,1,2,4,4,3,4,5,6,7,8,9};
//        System.out.println(BF(arr,7));
//        System.out.println(Optimal(arr,7));
        System.out.println(BetterWithNegativeNum(arr,7));
    }
}
