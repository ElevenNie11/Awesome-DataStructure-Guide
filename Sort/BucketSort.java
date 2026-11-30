package Sort;
import java.util.Arrays;
// 桶排序的核心思路：先按数值范围把元素分到不同的桶里，再分别排好每个桶，最后按桶的顺序合并
// 桶内部可以用插入排序、快速排序或其他排序方法：桶排序本身不限定具体方法，关键是先分组，再分别排序，最后合并
public class BucketSort{
    private static void bucketSort(int[] arr){
        if(arr == null || arr.length <= 1) return ;
        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        int bucketSize = 10;                        // 按每10个数分一桶
        int bucketCount = max / bucketSize + 1;     // 需要的桶的总数量
        int[] bucketCounts = new int[bucketCount];  // 先统计每个桶分别盛放多少个数
        for(int element: arr){
            int bucketIndex = element / bucketSize;
            bucketCounts[bucketIndex]++;
        }
        
        // 创建数组：盛放数组中的元素
        int[][] buckets = new int[bucketCount][];
        for(int i = 0; i < bucketCount; i++){
            buckets[i] = new int[bucketCounts[i]];
        }

        // 把数字放入对应的桶
        int[] index = new int[bucketCount];
        for(int element: arr){
            int bucketIndex = element / bucketSize;
            buckets[bucketIndex][index[bucketIndex]] = element;
            index[bucketIndex]++; 
        }

        // 分别排序每个桶
        for(int i = 0; i < bucketCount; i++){
            Arrays.sort(buckets[i]);
        }

        // 按桶的顺序写回数组
        int newIndex = 0;
        for(int[] bucket: buckets){
            for(int element: bucket){
                arr[newIndex] = element;
                newIndex++;
            }
        }
    }

    // 测试桶排序
    public static void main(String[] args){
        int[] arr = new int[] {12, 17, 7, 9, 156, 89};
        bucketSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
