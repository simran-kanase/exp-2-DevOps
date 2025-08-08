public class Maxnum {
    public static int maxNum(int arr[]){
        int largest = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            if(largest<arr[i]){
                largest = arr[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        int arr[] = {1,3,6,4,5};
        int r = maxNum(arr);   
        System.out.println("max num = "+r);
    }
}
