package Arrays;

public class intersecting_2_arrays {

    public static void main(String[] args) {

        int arr1[] = {1, 2, 2, 4, 5, 6, 6};
        int arr2[] = {2, 4, 5, 6, 6};

        int result[] = new int[arr2.length];
        int visited[] = new int[arr2.length];

        int k = 0;

        for (int i = 0; i < arr1.length; i++) {

            for (int j = 0; j < arr2.length; j++) {

                if (arr1[i] == arr2[j] && visited[j] == 0) {

                    result[k] = arr1[i];
                    k++;
                    visited[j] = 1;
                    break;
                }
            }
        }

        for (int i = 0; i < k; i++) {
            System.out.print(result[i] + " ");
        }
    }
}




//ELEMENTS FROM BOTH ARRAYS ARE PRINTED 
//LIKE IF THERE ARE 2 -> 6 IN ARRAY 1 AND IN ARRAY 2 THEN BOTH THE 6 ARE PRINTED
//IT IS NOT LIKE PRINTING THE SAME ELEMENTS 

