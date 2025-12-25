package Arrays.Easy;

public class LeftRotateByOne {
    public static void leftRotateByOne(int arr []){
        int temp = arr[0];
        for(int i=0;i<arr.length-1;i++){
            arr[i]=arr[i+1];
        }
        arr[arr.length-1]=temp;
    }
//brute forece method
    public static void leftRotateByN(int arr[],int rotation){
        rotation=rotation%arr.length;
        int temp [] = new int[rotation];
        for(int i=0;i<rotation;i++){
            temp[i]=arr[i];
        }
        for(int i=rotation;i<arr.length;i++){
            arr[i-rotation]=arr[i];
        }
        for(int i=0;i<temp.length;i++){
            arr[arr.length-rotation+i]=temp[i];
        }
    }

    public static void reverse(int arr [] ,int si,int ei){
        while(si<ei){
            int temp = arr[ei];
            arr[ei]=arr[si];
            arr[si]=temp;
            si++;ei--;
        }
    }
    //optimal approach
    public static void leftrotateOptimal(int [] arr,int rotation){
        rotation=rotation%arr.length;
        reverse(arr,0,rotation-1);
        reverse(arr,rotation,arr.length-1);
        reverse(arr,0,arr.length-1);
    }

    public static void rightRotateOptimal(int [] arr,int rotation){
        rotation=rotation%arr.length;
        reverse(arr,0,arr.length-1);
        reverse(arr,0,rotation-1);
        reverse(arr,rotation,arr.length-1);

    }
    public static void main(String args[]){
        int arr []= {2,4,5,6,7,8,9,10};
//        leftRotateByOne(arr);
//        leftRotateByN(arr,2)
//        leftrotateOptimal(arr,2);
        rightRotateOptimal(arr,2);
        for(int i =0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
