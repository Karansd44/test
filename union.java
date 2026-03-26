import java.util.*;

public class union {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();

        int[] a = { 1, 2, 3 };
        int[] b = { 3, 4, 5 };
        for (int x : a)
            set.add(x);
        for (int x : b)
            set.add(x);
        System.out.println(set);
    }
}