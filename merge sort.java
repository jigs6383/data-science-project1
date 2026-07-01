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
        mergeSort(left,right,arr);

      
    }

    private static void merge(int left[],int right[],int[]arr){
        int leftSize=arr.length/2;
        int rightSize=length-leftSize;
        int i=0,l=0,r=0;
        while(l<leftsize && r<rightSize){
            if(left[l]<right[r]){
                arr[i]=left[l]
                i++:
                l++;
            }
            else{
                arr[i]=right[r]
                i++;
                r++;
            }
        }
        while(l<leftsize){
            arr[i]=left[l]
            i++;
            l++;
        }
        while(r<rightsize){
            arr[i]=right[r]
            i++;
            r++; 
        }        
        }
    }
}
