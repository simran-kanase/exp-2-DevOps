public class PairsNew {
    public static void printPairs(int[] arr){
        int totalPairs = 0;
        int curr;
        for(int i = 0; i<arr.length;i++){
            curr = arr[i];
            for(int j = i+1;j<arr.length;j++){
                System.out.print("("+curr+" , "+ arr[j] + " ) ");
                totalPairs++;
            }
            System.out.println("");
        }
        System.out.println("Total pairs "+ totalPairs);// (n*(n-1))/2
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        printPairs(arr);
    }
}
