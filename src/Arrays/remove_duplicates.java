
package Arrays;

public class remove_duplicates {

    public static void main(String[] args) {

        int arr[] = {1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6};

        int pos = 0;

        for (int i = 1; i < arr.length; i++) {

            if (arr[pos] != arr[i]) {

                pos++;
                arr[pos] = arr[i];
            }
        }

        for (int i = 0; i <= pos; i++) {

            System.out.print(arr[i] + " ");
        }
    }
}

