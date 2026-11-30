package Sort;

public class RadixSort_readable{
    private static void radixSort(int[] arr){
        if(arr == null || arr.length <= 1) return ;
        int max = arr[0];
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        for(int radix = 1; max / radix > 0; radix *= 10){

        }
    }
    public static void main(String[] args){
        int[] arr = {123, 7, 89, 456, 34};
        radixSort(arr);
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
