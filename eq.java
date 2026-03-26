public class eq {
    public static void main(String[] args) {
        int[] arr = { 1, 3, 5, 2, 2 };

        for (int i = 0; i < arr.length; i++) {

            int l = 0;
            int r = 0;
            for (int j = 0; j < i; j++)
                l += arr[j];

            for (int j = i + 1; j < arr.length; j++)
                r += arr[j];

            if (l == r)
                System.out.println("Equilibrium index = " + i);
        }
    }
}
