public class LinearSearchNew {
    public static int LinearSearch(int arr[],int key){
        for(int i = 0;i<arr.length;i++){
            if(arr[i] == key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        // int arr[] = new int[10];
        int arr[] = {10,30,45,67,89,43,25,63,66,78};
        int key = 33;
        int r = LinearSearch(arr,key);
        if(r == -1){
            System.out.println("Key is not present");
        }
        else{
            System.out.println("Key present at index : "+r);
        }
    }
}
