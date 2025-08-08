public class BinarySearchNew {
    public static int BinarySearch(int arr[],int key){
        int start = arr[0];
        int end = arr.length;
        while(start<end){
            int mid = (start+end)/2;
            if(arr[mid] ==key ){
                return mid;
            }
            else if(arr[mid]<key){
                start = mid+1;
            }
            else{
                end = mid -1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {1,4,6,8,12,34,56,66,78,88,90,99};
        int r = BinarySearch(arr, 999);
        if(r == -1){
            System.out.println("key not found");
        }
        else{
            System.out.println("key found at index " + r);
        }
    }
}
