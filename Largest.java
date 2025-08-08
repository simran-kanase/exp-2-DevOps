import java.util.*;
public class Largest {
    public static int Large(int arr[]){
        int max = Integer.MIN_VALUE;
        for(int i =0;i<arr.length;i++){
            if(max <= arr[i]){
                max =arr[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array element:");
        for(int i = 0;i<arr.length ;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("max number:"+Large(arr));
        
    }
}
