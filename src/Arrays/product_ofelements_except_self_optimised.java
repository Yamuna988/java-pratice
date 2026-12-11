
package Arrays;

public class product_ofelements_except_self_optimised {

    public static void main(String[] args) {

        int arr[] = {1, 4, 3, 2, 9, 8, 2, 8};

        int result[] = new int[arr.length];

        result[0] = 1;

        // Left product
        for (int i = 1; i < arr.length; i++) {

            result[i] = result[i-1] * arr[i-1];
        }

        // Right product
        int rightprod = 1;

        for (int j = arr.length-1; j >= 0; j--) {

            result[j] = rightprod * result[j];

            rightprod = rightprod * arr[j];
        }

        // Print result
        for (int i = 0; i < arr.length; i++) {

            System.out.print(result[i] + " ");
        }
    }
}
