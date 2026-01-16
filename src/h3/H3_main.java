package h3;

import java.util.*;

public class H3_main {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(mergeSort(new int[] {3, 4, 1, 2, 5, 8, 7, 9, 3, 4, 6, 7, 3, 2, 5, 6})));
    }

    public static int[] mergeSort(int[] a) {
        if (a.length == 0 || a.length == 1) return a;
        if (a.length == 2) return new int[] {Math.min(a[0], a[1]), Math.max(a[0], a[1])};
        int n = a.length / 2;
        int[] b = Arrays.copyOfRange(a, 0, n);
        int[] c = Arrays.copyOfRange(a, n, a.length);
        b = mergeSort(b); c = mergeSort(c);
        int[] r = new int[a.length];
        for (int i = 0, j = 0; i < b.length || j < c.length;) {
            if (i >= b.length) {
                r[i+j] = c[j++];
            } else if (j >= c.length) {
                r[i+j] = b[i++];
            } else if (b[i] < c[j]) {
                r[i+j] = b[i++];
            } else {
                r[i+j] = c[j++];
            }
        }
        return r;
    }
}
