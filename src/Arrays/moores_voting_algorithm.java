
package Arrays;

public class moores_voting_algorithm {

    public static void main(String[] args) {

        int arr[] = {1, 2, 2, 9, 2, 2, 2, 4};

        int count = 0;
        int element = 0;

        for (int i = 0; i < arr.length; i++) {

            if (count == 0) {

                count = 1;
                element = arr[i];

            }
            else if (arr[i] == element) {

                count++;

            }
            else {

                count--;
            }
        }

        System.out.println("Majority element is: " + element);
    }
}
