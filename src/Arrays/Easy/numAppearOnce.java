package Arrays.Easy;

import java.util.HashMap;
import java.util.Map;

public class numAppearOnce {
    //BF
    public static int OnceBF(int [] arr){
        for(int i=0;i<arr.length;i++){
            boolean flag = false;
            for(int j=0;j<arr.length;j++){
                if(arr[j]==arr[i] && i!=j){
                    flag=true;
                    break;
                }
            }
            if(!flag)return arr[i];
        }
        return -1;
    }

    //Better
    public static int OnceBetter(int arr [] ){
        Map<Integer,Integer> map = new HashMap<>();
        for(int a : arr){
            if(map.containsKey(a)){
                map.put(a, map.get(a) +1);
            }else {
                map.put(a,1);
            }
        }
        for(int a : map.keySet()){
            if(map.get(a)==1){
                return a;
            }
        }
        return -1;
    }
    //Optimal
    //XOR is same elements gives zero and with 0 gives the same number;
    public static int OnceOptimal(int [] arr){
        int ans=0;
        for(int a : arr){
            ans^=a;
        }
        return ans;
    }
    public static void main(String args []){
        int arr [] = {1,2,2,3,3,4,4,5,5};
//        System.out.println(OnceBF(arr));
        System.out.println(OnceBetter(arr));
//        System.out.println(OnceOptimal(arr));
    }
}
