package Arrays.Easy;

public class RemoveDuplicatesSorted {
    public static int removeDuplicates(int [] arr){
        int j=0;
        for(int i =1;i<arr.length;i++){
            if(arr[j]!=arr[i]){
                j++;
                arr[j]=arr[i];

            }
        }
        return j+1;

    }
    public static void main(String args []){
        int arr [] = {1,2,2,3,3,4,4,4,4,4,4,4,4,4,5,6,6,7,8,8,9};
        int idx=removeDuplicates(arr);
        for(int i =0;i<idx;i++){
            System.out.println(arr[i]);
        }

    }
}
