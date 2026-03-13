import java.util.*;

public class ArrayList1 {
    public static void main(String[] args) {
        int[] a = { 1, 5, 6 };
        int[] b = { 2, 3, 4 };
        List<Integer> res = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                res.add(a[i]);
                i++;
            } else {
                res.add(b[j]);
                j++;
            }
        }
        while (i < a.length) {
            res.add(a[i]);
            i++;
        }
        while (j < b.length) {
            res.add(a[j]);
            j++;
        }

        System.out.println(res);
    }
}
