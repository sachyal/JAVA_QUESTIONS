import java.util.Scanner;

public class Question50 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("sum of diagonals elements in a 2-d matrix");
        int arr[][] = new int[3][3];
        int i, j;
        int pd = 0;
        int rd = 0;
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

        for (i = 0; i < arr.length; i++) {
            pd = pd + arr[i][i];
            rd = rd + arr[i][arr.length - 1 - i];

        }

        System.out.println("sum of diagonals in a matrix " + (pd + rd));

    }

}
