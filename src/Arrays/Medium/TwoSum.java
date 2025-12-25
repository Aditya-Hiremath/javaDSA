package Arrays.Medium;

import java.util.*;

public class TwoSum {
    public static List<List<Integer>> BF(List<Integer> arr , int K ){
        List<List<Integer>> sumPairs = new ArrayList<>();
        for(int i=0;i<arr.size()-1;i++){
            int sum=0;
            for(int j=i+1;j<arr.size();j++){
                if(arr.get(i)+arr.get(j)==K){
                    sumPairs.add(Arrays.asList(arr.get(i),arr.get(j)));
                }
            }
        }
        return sumPairs;
    }

    public static List<List<Integer>> Better(List<Integer> arr , int K){
        List<List<Integer>> sumPairs = new ArrayList<>();
        Collections.sort(arr);
        int left=0;
        int right=arr.size()-1;
        while(left<right){
            if(arr.get(left)+arr.get(right)>K){
                right--;
            }else if(arr.get(left)+arr.get(right)<K){
                left++;
            }else {
                sumPairs.add(Arrays.asList(arr.get(left),arr.get(right)));
                right--;
                left++;
            }
        }
        return sumPairs;
    }
    public static List<List<Integer>> BetterWithHash(List<Integer> arr , int K){
        List<List<Integer>> sumPairs = new ArrayList<>();
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.size();i++){
            int rem = K-arr.get(i);
            if(map.containsKey(rem)){
                sumPairs.add(Arrays.asList(rem,arr.get(i)));
            }
            map.put(arr.get(i),i);
        }
        return sumPairs;
    }
    public static void main(String args []){
        List<Integer> arr = Arrays.asList(1,3,4,5,6,7,2,8,9,10);
//        System.out.println(BF(arr,15));
//        System.out.println(Better(arr,15));
        System.out.println(BetterWithHash(arr,15));
    }
}
