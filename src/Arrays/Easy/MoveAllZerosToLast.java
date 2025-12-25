package Arrays.Easy;

import java.util.ArrayList;
import java.util.List;

public class MoveAllZerosToLast {
    //BruteForce
    public static void zerosToLast(int arr []){
        List<Integer> temp = new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                temp.add(arr[i]);
            }
        }
       for(int i =0;i<temp.size();i++){
           arr[i]=temp.get(i);
       }
       for(int i = temp.size();i<arr.length;i++){
           arr[i]=0;
       }

    }

    //Optimal
     public static void zerosToLastOptimal(int arr [] ){
     int j = -1;
     for(int i =0;i<arr.length;i++){
         if(arr[i]==0){
             j=i;
             break;
         }
     }
     if(j==-1)return;

     for(int i = j+1;i<arr.length;i++){
         if(arr[i]!=0){
             int temp = arr[j];
             arr[j]=arr[i];
             arr[i]=temp;
             j++;
         }
     }


     }
    public static void main(String args [] ){
        int arr [] = {1,2,0,3,4,0,5,0,6,0,7,9,0};

//        zerosToLast(arr);
        zerosToLastOptimal(arr);
        for(int i =0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

    }
}
