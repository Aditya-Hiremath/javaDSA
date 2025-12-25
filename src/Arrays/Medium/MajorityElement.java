package Arrays.Medium;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {
    public static int BF(int arr []){
        int n = arr.length/2;
        for(int i =0;i<arr.length;i++){
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            if(count>n)return arr[i];
        }
        return -1;
    }
    public static int Better(int arr []){
        int n = arr.length/2;
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey((arr[i]))){
                map.put(arr[i],map.get(arr[i])+1);
            }else{
                map.put(arr[i],1);
            }
        }
        for(int a : map.keySet()){
            if(map.get(a)>n)return a;
        }
        return -1;
    }
    //Moore's majority voting
    public static int Optimal(int arr [] ){
        int el=0;
        int count=0;

        for(int a : arr){
            if(count==0){
                el=a;
                count=1;
            }else if(a==el){
                count++;
            }else {
                count--;
            }
        }
        int verify=0;
        for(int a : arr){
            if(a==el)verify++;
        }
        if(verify>arr.length/2)return el;
        return -1;
    }
    public static void main(String args []){
        int arr [] = {1,2,3,2,2,5,2,6,2};
//        System.out.println(BF(arr));
//        System.out.println(Better(arr));
        System.out.println(Optimal(arr));
    }
}
