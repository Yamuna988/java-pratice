
package Patterns;

public class diamond {

    public static void main(String[] args) {

        int n = 5;
        int space = n / 2;
        int star = 1;
        int mid = n / 2 + 1;

        for (int i = 1; i <= n; i++) {

            // Spaces
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }

            // Stars
            for (int k = 1; k <= star; k++) {
                System.out.print("*");
            }

            if (i < mid) {
                space--;
                star = star + 2;
            } else {
                space++;
                star = star - 2;
            }

            System.out.println();
        }
    }
}

//IT WILL ONLY WORK WITH ODD NUMBERS