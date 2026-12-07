
package Number_Patterns;

public class pattern2 {

    public static void main(String[] args) {

        int n = 5;

        for (int i = 1; i <= n; i++) {

            char c = 'A';

            for (int j = 1; j <= n*2-1; j++) {

                if ((i + j >= n + 1) && (j - i <= n - 1)) {
                	{
                		if(j<=n)
                		{
                			   System.out.print(c);
                               c++;

                		}
                		else
                		{
                			c=(char)(c-2);
                			System.out.print(c);
                			c++;
                		}
                	}

                 
                } else {

                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
