import java.util.*;
class LinearSearch{
    static int linearSearch(int array[],int key){
        for(int i = 0; i<array.length ;i++){
            if(array[i] == key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int array[] = new int[n];
        System.out.println("Enter the elements in array:");
        for(int i = 0;i<n;i++){
            array[i] = sc.nextInt();
        }
        System.out.print("Enter the elements to search:");
        int key = sc.nextInt();
        int result = linearSearch(array,key);
        if(result == -1){
            System.out.println("Element is not present");
        }
        else{
            System.out.println("Element is present at index "+ result);
        }
        
        //         String message = (result == -1) ? "Element is not found" : "Element is found at index " + result;
        // System.out.println(message);
            

    }
}