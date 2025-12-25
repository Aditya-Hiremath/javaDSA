package sorting;

public class quickSortPractice {

    public static void quickSort(int [] arr, int si , int ei){
        if(si>=ei)return;

        int pivot = partition(arr,si,ei);
        quickSort(arr,si,pivot-1);
        quickSort(arr,pivot+1,ei);
    }
    public static int partition(int arr [] , int si,int ei){
        int pivot = arr[ei];
        int i = si-1;

        for(int j=si;j<ei;j++){
            if(arr[j]<pivot){
                i++;
                int temp = arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }


        }
        i++;
        int temp = arr[i];
        arr[i]=pivot;
        arr[ei]=temp;
        return i;
    }

    public static void main(String args [] ) {
        int arr[] = {55, 34, 64, 23, 22, 56, 3};
        quickSort(arr,0,arr.length-1);
        for(int i =0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
