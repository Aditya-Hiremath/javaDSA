package Arrays.Easy;

public class ReverseArray {
    public static void main(String args []){
        int arr []= {2,4,5,6,7,8,9,10};

       int ei = arr.length-1;
       int si= 0;
       while(si<ei){
           int temp = arr[si];
           arr[si]=arr[ei];
           arr[ei]=temp;
           si++;ei--;
       }

        for(int i =0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
