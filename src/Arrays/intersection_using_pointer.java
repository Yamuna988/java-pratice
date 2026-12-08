
package Arrays;

public class intersection_using_pointer {

    public static void main(String[] args) {

        int a[] = {1, 2, 2, 4, 6, 6, 8};
        int b[] = {2, 2, 4, 6, 6, 8};

        int result[] = new int[Math.min(a.length, b.length)];

        int i = 0, j = 0, k = 0;

        while (i < a.length && j < b.length) {

            if (a[i] < b[j]) {

                i++;
            }
            else if (a[i] > b[j]) {

                j++;
            }
            else {

                result[k] = a[i];

                i++;
                j++;
                k++;
            }
        }

        for (int x = 0; x < k; x++) {

            System.out.print(result[x] + " ");
        }
    }
}

