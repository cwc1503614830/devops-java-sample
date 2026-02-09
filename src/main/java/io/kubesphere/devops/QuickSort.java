package io.kubesphere.devops;

/**
 * 快速排序算法实现。
 * <p>
 * 时间复杂度：平均 O(n log n)，最坏 O(n^2)
 * 空间复杂度：O(log n)（递归栈）
 */
public class QuickSort {

    /**
     * 对整型数组进行原地快速排序（升序）。
     *
     * @param arr 待排序数组
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        quickSort(arr, 0, arr.length - 1);
    }

    /**
     * 递归快速排序。
     *
     * @param arr  数组
     * @param low  左边界（包含）
     * @param high 右边界（包含）
     */
    private static void quickSort(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }

        int pivotIndex = partition(arr, low, high);
        quickSort(arr, low, pivotIndex - 1);
        quickSort(arr, pivotIndex + 1, high);
    }

    /**
     * 分区操作：选取最后一个元素作为基准，将小于基准的元素移到左边，
     * 大于基准的元素移到右边，并返回基准元素最终所在的索引。
     *
     * @param arr  数组
     * @param low  左边界
     * @param high 右边界（基准元素）
     * @return 基准元素的最终位置
     */
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    /**
     * 交换数组中两个位置的元素。
     */
    private static void swap(int[] arr, int a, int b) {
        if (a == b) {
            return;
        }
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}
