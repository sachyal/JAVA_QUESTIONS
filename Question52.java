import java.util.Scanner;

public class Question52 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("sort each row in matrx");
        int arr[][] = new int[3][3];
        int i, j, k;
        int temp;

        for (i = 0; i < arr.length; i++) {
            for (j = 0; j < arr[i].length; j++) {
                System.out.print("row " + (i + 1) + "column " + (j + 1) + ": ");
                arr[i][j] = scanner.nextInt();
            }
        }
        System.out.println("matrix before row sorting");
        for (i = 0; i < arr.length; i++) {
            for (j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
        for (i = 0; i < arr.length; i++) {

            for (j = 0; j < arr[i].length; j++) {

                for (k = j + 1; k < arr[i].length; k++) {
                    if (arr[i][j] > arr[i][k]) {
                        temp = arr[i][j];
                        arr[i][j] = arr[i][k];
                        arr[i][k] = temp;
                    }
                }

            }

        }

        System.out.println("matrix After row sorting");
        for (i = 0; i < arr.length; i++) {
            for (j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }

    }

}
