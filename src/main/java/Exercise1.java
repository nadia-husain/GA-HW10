import java.util.Arrays;

public class Exercise1 {
    public static void rotate(int[] arr, int d, int n) {
        if (n >= d) {
            int[] arr1 = Arrays.copyOfRange(arr, 0, d);
            int[] arr2 = Arrays.copyOfRange(arr, d, arr.length);

            int[] result = new int[arr.length];

            // split the array into 2 arrays, the part which will be rotated, and the part that will stay the same then glued them together
            System.arraycopy(arr2, 0, result, 0, arr2.length);
            System.arraycopy(arr1, 0, result, arr2.length, arr1.length);

//            System.out.println(Arrays.toString(arr1));
//            System.out.println(Arrays.toString(arr2));

            System.out.println(Arrays.toString(result));
        } else {
            System.out.println("position cannot be greater than array size!");
        }
    }

    public static void main(String[] args) {
        int [] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        rotate(arr, 3, 7);

        int [] arr1 = {100, 90, 80, 70, 60, 50, 40, 30};
        rotate(arr1, 2, 7);
    }
}
