
package Arrays;

public class product_ofelements_except_self {

    public static void main(String[] args) {

        int arr[] = {1, 4, 3, 2, 9, 8, 2, 8};

        int result[] = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {

            int product = 1;

            for (int j = 0; j < arr.length; j++) {

                if (j == i) {
                    continue;
                }

                product = product * arr[j];
            }

            result[i] = product;
        }

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
