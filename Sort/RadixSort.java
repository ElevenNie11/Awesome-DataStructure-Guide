package Sort;

// Sort non-negative integers digit by digit, from the ones place to the highest place.

public class RadixSort{
    public static void radixSort(int[] arr){
        if(arr == null || arr.length <= 1){
            return ;
        }
        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        
    }


    // 测试基数排序
    public static void main(String[] args){
        int[] arr = {170, 45, 75, 90, 802, 24, 2, 66};
        radixSort(arr);
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}