import java.util.Scanner;

public class Question56 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Multiplication of matrix");
        int arr[][] = new int[3][3];
        int arr2[][] = new int[3][3];
        int i, j;
        int submat[][] = new int[3][3];

        System.out.println("enter values for matrix 1");
        for (i = 0; i < arr.length; i++) {
            for (j = 0; j < arr[i].length; j++) {
                System.out.print("row " + (i + 1) + "column " + (j + 1) + ": ");
                arr[i][j] = scanner.nextInt();
            }
        }
        System.out.println("matrix 1");
        for (i = 0; i < arr.length; i++) {
            for (j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Input values for matrix two");
        for (i = 0; i < arr2.length; i++) {
            for (j = 0; j < arr2[i].length; j++) {
                System.out.print("row " + (i + 1) + "column " + (j + 1) + ": ");
                arr2[i][j] = scanner.nextInt();
            }
        }

        System.out.println("matrix 2");
        for (i = 0; i < arr2.length; i++) {
            for (j = 0; j < arr2[i].length; j++) {
                System.out.print(arr2[i][j] + " ");
            }
            System.out.println();
        }

        for (i = 0; i < arr.length; i++) {

            for (j = 0; j < arr[i].length; j++) {
                submat[i][j] = arr[i][j] * arr2[i][j];

            }

        }

        System.out.println("multiplication of two matrix ");
        for (i = 0; i < submat.length; i++) {
            for (j = 0; j < submat[i].length; j++) {
                System.out.print(submat[i][j] + " ");
            }
            System.out.println();
        }

    }

}
