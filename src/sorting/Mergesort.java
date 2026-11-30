package sorting;

import java.util.Arrays;

public class Mergesort {
    public static void main(String[] args) {
        int a[] = {12, 34, 11, 23, 1, 67, 9, 77};
        System.out.println(Arrays.toString(a));
        divide(a, 0, a.length - 1);
        System.out.println("After sorting: " + Arrays.toString(a));
    }

    public static void divide(int[] a, int li, int hi) {
        if (li < hi) {
            int mid = li + (hi - li) / 2; 
            System.out.println(mid);
            divide(a, li, mid);
            divide(a, mid + 1, hi);
            merge(a, li, mid, hi);
        }
    }

    public static void merge(int[] a, int li, int mid, int hi) {
        int temp[] = new int[hi - li + 1];
        int left = li, right = mid + 1, index = 0; 

        while (left <= mid && right <= hi) {
            if (a[left] <= a[right]) {
                temp[index++] = a[left++];
            } else {
                temp[index++] = a[right++];
            }
        }

        while (left <= mid) {
            temp[index++] = a[left++];
        }

        while (right <= hi) {
            temp[index++] = a[right++];
        }

        for (int i = 0; i < temp.length; i++) {
            a[li + i] = temp[i];
        }
    }
}
