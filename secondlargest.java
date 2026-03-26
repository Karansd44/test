public class secondlargest {
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 5, 6};
        int max1, max2;
        if(arr[0] > arr[1])
        {
            max1 = arr[0];
            max2 = arr[1];
        }
        else 
        {
             max1 = arr[1];
             max2 = arr[0];
        }
        for (int i = 2; i < arr.length; i++) {
            if (arr[i] > max1) {
                max2 = max1;
                max1 = arr[i];
            } else if (arr[i] > max2) {
                max2 = arr[i];
            }
        }

            System.out.println("The second largest element is: " + max2);

    }
}