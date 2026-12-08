package Arrays;

public class majority_element {

    public static void main(String[] args) {

        int arr[] = {1, 2, 2, 9, 2, 2, 2, 4};

        int n = arr.length;

        for (int i = 0; i < arr.length; i++) {

            int count = 1;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count > n / 2) {

                System.out.println(arr[i] + " is a majority");
            }
            else
            {
            	System.out.println(arr[i] + " is not a majority");
            }
        }
    }
}
