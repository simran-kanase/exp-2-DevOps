public class FirstArray {
     public static void updateArray(int[] arr,int count){
        count = 10;
        for(int i = 0; i<arr.length;i++){
            arr[i]++;
        }
     }
     public static void printArray(int[] arr){
        System.out.println("Array:");
        for(int i =0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
     }
     public static void main(String[] args) {
        int count = 5;
        int arr[] = new int[3];
        arr[0] = 96;
        arr[1] = 97;
        arr[2] = 98;
        updateArray(arr, count);
        printArray(arr);
        System.out.println("not changed "+count);
     }
}
