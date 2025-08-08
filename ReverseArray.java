public class ReverseArray{
    static void reverse(int array[]){
        int first = 0, last = array.length-1;

        while(first < last){
            int temp = array[first];
            array[first] = array[last];
            array[last] = temp;
            first++;
            last--;
        }
    }
    public static void main(String[] args){
        int array[] = {3,4,6,7,9};
        reverse(array);
    
        for (int i = 0; i < array.length; i++){
            System.out.println(array[i]);
        }
    }
}