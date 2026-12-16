class Solution {
    public int[] sortArray(int[] nums) {
      int si = 0;
      int end = nums.length-1;

      mergeSort(nums, si, end);

      return nums;
    }

    public static void mergeSort(int arr[], int si, int end){
        if(si >= end){
            return;
        }

        int mid = si + (end - si)/2;

        mergeSort(arr, si, mid);
        mergeSort(arr, mid+1, end);

        merge(arr, si, mid, end);        
    }

    public static void merge(int arr[], int si, int mid, int end){
        int temp[] = new int[end - si + 1];

        int i = si;
        int j = mid+1;
        int k = 0;

        while(i <= mid && j <= end){
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++;
            }else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        while(i <= mid){
            temp[k++] = arr[i++];
        }

        while(j <= end){
            temp[k++] = arr[j++];
        }

        for( k=0, i=si; k<temp.length; k++, i++){
            arr[i] = temp[k];
        }
    }
}