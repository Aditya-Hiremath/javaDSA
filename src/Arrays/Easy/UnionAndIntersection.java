package Arrays.Easy;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class UnionAndIntersection {
    //bruteForce
    public static int[] UnionBF(int arr1[],int arr2 [] ){
        Set<Integer>  set = new TreeSet<>();

        for(int a :arr1){
            set.add(a);
        }
        for(int a : arr2){
            set.add(a);
        }
        int arr [] = new int[set.size()];
        int i=0;
        for(int a : set){
            arr[i]=a;
            i++;
        }
        return arr;
    }

    //Brute force
    public static int [] IntersectionBF(int arr1[],int arr2[]){
        Set<Integer> set = new TreeSet<>();

        Set<Integer> intersection = new TreeSet<>();

        for(int a : arr1){
            set.add(a);
        }

        for(int a : arr2){
            if(set.contains(a)){
                intersection.add(a);
            }
        }
        int arr [] = new int[intersection.size()];
        int i =0;
        for(int a :intersection){
            arr[i++]=a;
        }
        return  arr;
    }

    //Union Optimal
    public static List<Integer> UnionOptimal(int [] arr1, int [] arr2){
        List<Integer> union = new ArrayList<>();
        int i =0;
        int j = 0;
        int n1 = arr1.length;
        int n2 = arr2.length;

        while(i<n1 && j<n2){
            if(arr1[i]<arr2[j]){
                if(union.size()==0||union.getLast()!=arr1[i]){
                    union.add(arr1[i]);
                }
                i++;
            }else {
                if(union.size()==0||union.getLast()!=arr2[j]){
                    union.add(arr2[j]);
                }
                j++;
            }
        }
        while(i<n1){
            if(union.size()==0||union.getLast()!=arr1[i]){
                union.add(arr1[i]);
            }
            i++;
        }
        while(j<n2){
            if(union.size()==0||union.getLast()!=arr2[j]){
                union.add(arr2[j]);
            }
            j++;

        }
        return union;
    }

    public static List<Integer> IntersectionOptimal(int [] arr1 , int [] arr2){
        List<Integer> intersection = new ArrayList<>();
        int n1 = arr1.length;
        int n2 = arr2.length;
        int i=0;
        int j=0;
        while(i<n1 && j<n2){
            if(arr1[i]<arr2[j]){
                i++;
            }else if(arr1[i]>arr2[j]){
                j++;
            }else {
                intersection.add(arr1[i]);
                i++;
                j++;
            }

        }

        return intersection;
    }



    public static void main(String args [] ){

        int arr1 [] = {1,1,3,4,5,6,7,7,8};
        int arr2 [] = {2,2,3,4,5,6,6,9,10};
//        int arr [] = UnionBF(arr1,arr2);

//        int arr [] = IntersectionBF(arr1,arr2);


//        for(int i =0;i<arr.length;i++){
//            System.out.println(arr[i]);
//        }
//        List<Integer> arr = UnionOptimal(arr1,arr2);
        List<Integer> arr = IntersectionOptimal(arr1,arr2);
        System.out.println(arr);



    }
}
