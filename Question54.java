import java.util.Scanner;

public class Question54 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("sum of 2 matrix");
        int arr[][] = new int[3][3];
        int arr2[][] = new int[3][3];
        int i, j;
        int msum1 = 0;
        int msum2 = 0;

        for (i = 0; i < arr.length; i++) {
            for (j = 0; j < arr[i].length; j++) {
                System.out.print("row " + (i + 1) + "column " + (j + 1) + ": ");
                arr[i][j] = scanner.nextInt();
            }
        }
        System.out.println("matrix 1");
        for (i = 0; i < arr.length; i++) {
            for (j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }

        for (i = 0; i < arr2.length; i++) {
            for (j = 0; j < arr2[i].length; j++) {
                System.out.print("row " + (i + 1) + "column " + (j + 1) + ": ");
                arr2[i][j] = scanner.nextInt();
            }
        }

        System.out.println("matrix 2");
        for (i = 0; i < arr2.length; i++) {
            for (j = 0; j < arr2[i].length; j++) {
                System.out.print(arr2[i][j]);
            }
            System.out.println();
        }

        for (i = 0; i < arr.length; i++) {

            for (j = 0; j < arr[i].length; j++) {
                msum1 = msum1 + arr[i][j];

            }

        }

        for (i = 0; i < arr2.length; i++) {

            for (j = 0; j < arr2[i].length; j++) {
                msum2 = msum2 + arr2[i][j];

            }

        }

        System.out.println("sum of both matrix is: " + (msum1 + msum2));

    }

}
