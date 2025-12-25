package Arrays.Easy;

public class secondLargest {
    public static void main(String args []){
        int arr []= {90,90,2,4,5,6,23,87,2,87,7,8,9,10};
        int l = Integer.MIN_VALUE;
        int sl = Integer.MIN_VALUE;
        int s = Integer.MAX_VALUE;
        int ss = Integer.MAX_VALUE;

       for(int i =0;i<arr.length;i++){
           if(arr[i]>l){
               sl=l;
               l=arr[i];

           }else if(arr[i]<l && arr[i]>sl){
               sl=arr[i];
           }

           if(arr[i]<s){
               ss=s;
               s=arr[i];
           }else if(arr[i]>s && arr[i]<ss){
               ss=arr[i];
           }
       }
        System.out.println(sl+" "+ss);
    }
}
