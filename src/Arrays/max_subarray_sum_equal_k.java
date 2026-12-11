
// Brute Force Algorithm
package Arrays;

public class max_subarray_sum_equal_k {

    public static void main(String[] args) {

        int arr[] = {1, 4, -3, 2, 9, 8, -2, -8};

        int k = 10;
        int max = 0;

        for (int i = 0; i < arr.length; i++) {

            int sum = 0;

            for (int j = i; j < arr.length; j++) {

                sum = sum + arr[j];

                if (sum == k) {

                    int length = j - i + 1;

                    max = Math.max(max, length);
                }
            }
        }

        System.out.println("Maximum subarray length = " + max);
    }
}



//WE NEED TO FIND THE LARGEST LENGTH OF THE ARRAY WHERE THE SUM = VALUE OF K GIVEN