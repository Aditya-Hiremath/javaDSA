package Arrays.Medium;

public class SortArray0_1_2 {
    public static void BF(int arr []){
        divide(arr,0,arr.length-1);

    }
    public static void divide(int arr [] , int si , int ei){
        if(si>=ei){
            return;
        }
        int mid = (si+ei)/2;
        divide(arr,si,mid);
        divide(arr,mid+1,ei);
        conquer(arr,si,mid,ei);
    }
    public static void conquer(int arr [] , int si,int mid,int ei){
        int merged [] = new int[ei-si+1];
        int idx1=si;
        int idx2=mid+1;
        int x =0;
        while(idx1<=mid && idx2<=ei){
            if(arr[idx1]<arr[idx2]){
                merged[x++]=arr[idx1++];
            }else {
                merged[x++]=arr[idx2++];
            }
        }
        while(idx1<=mid){
            merged[x++]=arr[idx1++];
        }
        while(idx2<=ei){
            merged[x++]=arr[idx2++];
        }
        for(int i=0,j=si;i<merged.length;i++,j++){
            arr[j]=merged[i];
        }
    }

    public static void Better(int arr[]){
        int count1=0;
        int count0=0;
        int count2=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                count0++;
            }else if(arr[i]==1){
                count1++;
            }else {
                count2++;
            }
        }
        for(int i=0;i<count0;i++){
            arr[i]=0;
        }
        for(int i=count0;i<count1+count0;i++){
            arr[i]=1;
        }
        for(int i=count1+count0;i<count0+count1+count2;i++){
            arr[i]=2;
        }
    }
    public static void Optimal(int arr []){
        int low=0;
        int mid=0;
        int high=arr.length-1;
        while(mid<=high){
            if(arr[mid]==0){
                int temp = arr[low];
                arr[low]=arr[mid];
                arr[mid]=temp;
                low++;mid++;
            }else if(arr[mid]==1){
                mid++;
            }else{
                int temp = arr[mid];
                arr[mid]=arr[high];
                arr[high]=temp;
                high--;
            }
        }
    }
    public static void main(String args []){
        int arr [] = {0,1,1,2,2,1,1,0,0,1,0,2};
//        BF(arr);
//        Better(arr);
        Optimal(arr);
        for(int i : arr){
            System.out.println(i);
        }

    }
}
