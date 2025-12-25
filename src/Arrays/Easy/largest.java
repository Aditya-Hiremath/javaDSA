package Arrays.Easy;

import java.util.Arrays;

public class largest {
    public static void main(String args []){
        int arr []= {2,4,5,6,23,7,8,1,9,10};
        int max=arr[0];
        int min=arr[0];
        for(int i =0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println(max+" "+min);

        Arrays.sort(arr);
        System.out.println(arr[0]);
    }
}
