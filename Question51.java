import java.util.Scanner;

public class Question51 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("max number in each row, each column, & the whole matrix");
        int arr[][] = new int[3][3];
        int i, j;
        int maxr1 = arr[0][0];
        int maxr2 = arr[0][0];
        int maxr3 = arr[0][0];
        int maxcol1 = arr[0][0];
        int maxcol2 = arr[0][0];
        int maxcol3 = arr[0][0];
        int max = arr[0][0];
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
            if (maxr1 < arr[0][i]) {
                maxr1 = arr[0][i];
            }
            if (maxr2 < arr[1][i]) {
                maxr2 = arr[1][i];
            }
            if (maxr3 < arr[2][i]) {
                maxr3 = arr[2][i];
            }
            if (maxcol1 < arr[i][0]) {
                maxcol1 = arr[i][0];
            }
            if (maxcol2 < arr[i][1]) {
                maxcol2 = arr[i][1];
            }
            if (maxcol3 < arr[i][2]) {
                maxcol3 = arr[i][2];
            }

            for (j = 0; j < arr[i].length; j++) {
                if (max < arr[i][j]) {
                    max = arr[i][j];
                }
            }

        }
        System.out.println("max in row1: " + maxr1);
        System.out.println("max in row2: " + maxr2);
        System.out.println("max in row3: " + maxr3);
        System.out.println("max in col1: " + maxcol1);
        System.out.println("max in col2: " + maxcol2);
        System.out.println("max in col3: " + maxcol3);
        System.out.println("max in whole matrix: " + max);

    }

}
