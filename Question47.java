import java.util.Scanner;

public class Question47 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("input and display 2-d array in a matrix");
        int arr[][] = new int[2][3];
        int i, j;
        for (i = 0; i < arr.length; i++) {
            for (j = 0; j < arr[i].length; j++) {
                System.out.print("row " + (i + 1) + "column " + (j + 1) + ": ");
                arr[i][j] = scanner.nextInt();
            }
        }
        for (i = 0; i < arr.length; i++) {
            for (j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }

    }

}
