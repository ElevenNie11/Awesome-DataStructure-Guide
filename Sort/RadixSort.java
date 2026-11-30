package Sort;

// Sort non-negative integers digit by digit, from the ones place to the highest place.

public class RadixSort{
    public static void radixSort(int[] arr){
        if(arr == null || arr.length <= 1){
            return ;
        }
        // 找到最大值，确定迭代次数：例如最大值是156，那么就要迭代3次
        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        
        // 当前处理的数位：1是个位 / 10是十位 / 100是百位
        // 迭代总次数：最大值又几位数就迭代几次：max / radix > 0
        for(int radix = 1; max / radix > 0; radix *= 10){
            int[] bucket = new int[10];
            // 统计每个数字（0到9）在当前数位出现的次数
            for(int i = 0; i < arr.length; i++){
                int number = (arr[i] / radix) % 10;
                bucket[number]++;
            }
            // 累计次数，确定每个数字在结果数组中的位置
            for(int i = 1; i < bucket.length; i++){
                bucket[i] = bucket[i] + bucket[i - 1];
            }
            // 从右到左才稳定
            int[] temp = new int[arr.length];
            for(int i = arr.length - 1; i >= 0; i--){
                int number = (arr[i] / radix) % 10;
                temp[bucket[number] - 1] = arr[i];
                bucket[number]--;
            }

            // temp拷贝回原数组
            for(int i = 0; i < arr.length; i++){
                arr[i] = temp[i];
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