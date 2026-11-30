package Sort;

public class CountingSort{
    private static void countingSort(int[] arr){
        if(arr == null || arr.length <= 1)  return ;

        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        // 统计每个数字出现的次数
        int[] count = new int[max + 1];
        for(int i = 0; i < arr.length; i++){
            count[arr[i]]++;
        }

        // 按数字从小到大写回原数组
        int index = 0;
        for(int i = 0; i < count.length; i++){
            for(int j = 0; j < count[i]; j++){
                arr[index] = i;
                index++;
            }
        }
    }

    // 测试计数排序
    public static void main(String[] args){
        int[] arr = {4, 8, 2, 1, 2, 4};
        countingSort(arr);
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}