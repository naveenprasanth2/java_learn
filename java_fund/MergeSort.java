package java_fund;

import java.util.Arrays;

public class MergeSort {
    static void main() {
        int[] array = {1, 2, 2, 1, 2, 3, 4, 5, 6, 6, 666, 3, 2, 3, 4, 5, 6, 7, 8, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 9, 0, 1, 2};
        System.out.println("The array is not sorted " + Arrays.toString(array));
        mergeSort(array);
        System.out.println("The array is sorted " + Arrays.toString(array));
    }

    private static void mergeSort(int[] arr) {
        if (arr.length <= 1) return;
        int len = arr.length;
        int mid = len / 2;
        int[] left = new int[mid];
        int[] right = new int[len - mid];
        System.arraycopy(arr, 0, left, 0, mid);
        System.arraycopy(arr, mid, right, 0, len - mid);
        mergeSort(left);
        mergeSort(right);
        merge(arr, left, right);
    }

    private static void merge(int[] original, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                original[k++] = left[i++];
            } else {
                original[k++] = right[j++];
            }
        }
        while (i < left.length) {
            original[k++] = left[i++];
        }
        while (j < right.length) {
            original[k++] = right[j++];
        }
    }
}
