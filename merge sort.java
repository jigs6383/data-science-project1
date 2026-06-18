public class main{
    public static void main(String[] args){
        int arr[]={2,4,6,1,4,5,9,6,0,7};
        mergeSort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }

    private static void mergeSort(int[] arr) {
        int length=arr.length;
        if(length<2) return;
        int mid =length/2;
        int left[]=new int[mid];
        int right[]=new int[length-mid];
        for(int i=0;i<length;i++){
            if(i<mid){
                left[i]=arr[i];
            } else {
                right[i-mid]=arr[i];
            }
        }
        mergeSort(left);
        mergeSort(right);
        merge(left, right, arr);
    }

    private static void merge(int left[],int right[],int[]arr){
        int i=0,j=0,k=0;
        while(i<left.length && j<right.length){
            if(left[i]<=right[j]){
                arr[k++]=left[i++];
            } else {
                arr[k++]=right[j++];
            }
        }
        while(i<left.length){
            arr[k++]=left[i++];
        }
        while(j<right.length){
            arr[k++]=right[j++];
        }
    }
}
