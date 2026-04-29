import java.util.Scanner;

public class Question48 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("sum of all the arrows in a 2-d araay");
        int arr[][] = new int[3][3];
        int i, j;
        int r1 = 0;
        int r2 = 0;
        int r3 = 0;
        int col1 = 0;
        int col2 = 0;
        int col3 = 0;
        int d = 0;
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

            r1 = r1 + arr[0][i];
            r2 = r2 + arr[1][i];
            r3 = r3 + arr[2][i];
            col1 = col1 + arr[i][0];
            col2 = col2 + arr[i][1];
            col3 = col3 + arr[i][2];
            d = d + arr[i][i];

        }
        System.out.println("sum of r1 " + r1);
        System.out.println("sum of r2 " + r2);
        System.out.println("sum of r3 " + r3);
        System.out.println("sum of col1 " + col1);
        System.out.println("sum of col2 " + col2);
        System.out.println("sum of col3 " + col3);
        System.out.println("sum of diagonal " + d);

    }

}
