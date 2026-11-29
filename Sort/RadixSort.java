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

        // 暂存每一轮按当前数位排好的结果
int[] sortedByDigit = new int[arr.length];

// digitPlace 表示当前处理的数位：1是个位，10是十位，100是百位
for(long digitPlace = 1; max / digitPlace > 0; digitPlace *= 10){
    int[] digitCounts = new int[10];

    // 统计每个数字（0到9）在当前数位出现的次数
    for(int i = 0; i < arr.length; i++){
        int digit = (int)((arr[i] / digitPlace) % 10);
        digitCounts[digit]++;
    }

    // 转为累计次数，确定每个数字在结果数组中的位置范围
    for(int i = 1; i < digitCounts.length; i++){
        digitCounts[i] += digitCounts[i - 1];
    }

    // 从右向左放入结果，保证相同数位的元素顺序不变
    for(int i = arr.length - 1; i >= 0; i--){
        int digit = (int)((arr[i] / digitPlace) % 10);
        sortedByDigit[--digitCounts[digit]] = arr[i];
    }

    // 将这一轮的结果写回原数组，继续处理更高数位
    for(int i = 0; i < arr.length; i++){
        arr[i] = sortedByDigit[i];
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