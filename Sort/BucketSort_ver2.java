package Sort;
import java.util.ArrayList;
import java.util.Arrays;    // Arrays.toString(arr)必须要有
import java.util.List;
import java.util.Collections;

// @Content:BucketSort_ver2桶排序_版本2
// @Date: 2026-12-01
// @Author: Shiyi Nie(ElevenNie11)
// @Update: 让负整数也可以进行桶排序，使用List<List<Integer>>来存储桶，避免了创建二维数组时需要知道每个桶的大小的问题

public class BucketSort_ver2 {
    private static void bucketSort(int[] arr){
        if(arr == null || arr.length <= 1) return ;
        int max = arr[0];
        int min = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
            if(arr[i] < min){
                min = arr[i];
            }
        }

        // range 表示数组中数值覆盖的范围 range = 11 - (-2) + 1 = 14
        // bucketCount 表示实际创建了多少个桶
        int bucketCount = arr.length;
        int range = max - min + 1;
        List<List<Integer>> buckets = new ArrayList<>();
        for(int i = 0; i < bucketCount; i++){
            buckets.add(new ArrayList<>());
        }

        for(int i = 0; i < arr.length; i++){
            int bucketIndex = (arr[i] - min) * bucketCount / range;    // 把数映射到不同的桶上
            buckets.get(bucketIndex).add(arr[i]);
        }

        int index = 0;
        for(List<Integer> bucket: buckets){
            Collections.sort(bucket);    // 对每个桶内部进行排序
            for(int element: bucket){
                arr[index] = element;
                index++;
            }
        }
    }

    // 测试桶排序
    public static void main(String[] args){
        int[] arr = new int[] {4, 7, -2, 3, 0, 11};
        bucketSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
