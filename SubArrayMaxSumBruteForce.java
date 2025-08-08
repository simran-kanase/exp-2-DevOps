public class SubArrayMaxSumBruteForce {
    public static int maxSumSybArray(int[] arr){
        
        int maxSum = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            
            int start = i;
            for(int j = i;j<arr.length;j++){
                int end = j;
                int currSum = 0;
                for(int k = start;k<=end;k++){
                    System.out.print(arr[k]+" ");
                    currSum += arr[k];
                }
                System.out.println("\t\t sum  "+currSum);
                if(maxSum<currSum){
                    maxSum = currSum;
                }
            }
        }
        return maxSum;
    }
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5};
        System.out.println("max sum of subArray = "+maxSumSybArray(arr));
    }
}
