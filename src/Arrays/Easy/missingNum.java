package Arrays.Easy;

public class missingNum {
    //Brute Force
    public static int missingNumBF(int arr []){
        for(int i =1;i<=arr.length+1;i++){
            boolean flag=false;
            for(int j =0;j<arr.length;j++){
                if(arr[j]==i){
                    flag=true;
                    break;
                }
            }
            if(!flag)return i;
        }
        return -1;
    }

    //better
    public static int missingNumBetter(int arr [] ){
        int actualSum=0;
        int expectedSum=0;
        int n = arr.length+1;
        for(int a : arr){
            actualSum+=a;
        }
        expectedSum= n*(n+1)/2;
        return expectedSum-actualSum;
    }


    public static void main (String args []){
        int arr [] = {2,3,5,6,7,4,8,1,9,11};
//        System.out.println(missingNumBF(arr));
        System.out.println(missingNumBetter(arr));
    }
}
