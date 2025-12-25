package Arrays.Easy;

public class CheckIfSorted {
    public static boolean isSorted(int arr []){
        boolean flag = true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                flag=false;
                break;
            }
        }
        return flag;
    }
    public static void main(String args []){
        int arr []= {2,4,5,6,7,8,9,11,10};
        System.out.println(isSorted(arr));

    }
}
