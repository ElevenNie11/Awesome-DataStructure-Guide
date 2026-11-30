package Sort;

public class RadixSort_readable{
    private static void radixSort(int[] arr){
        if(arr == null || arr.length <= 1) return ;
        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        for(int radix = 1; max / radix > 0; radix *= 10){
            int[] bucket = new int[10];

            for(int i = 0; i < arr.length; i++){
                int digitPlace_number = (arr[i] / radix) % 10;
                bucket[digitPlace_number]++; 
            }

            // 注意：当我们要累计某个数位出现的总次数时，i的条件是小于bucket.length，而不是小于arr.length，否则会造成边界错误
            for(int i = 1; i < bucket.length; i++){
                bucket[i] = bucket[i] + bucket[i - 1];
            }

            int[] temp = new int[arr.length];
            for(int i = arr.length - 1; i >= 0; i--){
                int digitPlace_number = (arr[i] / radix) % 10;
                temp[bucket[digitPlace_number] - 1] = arr[i];
                bucket[digitPlace_number]--;
            }

            for(int i = 0; i < arr.length; i++){
                arr[i] = temp[i];
            }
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
