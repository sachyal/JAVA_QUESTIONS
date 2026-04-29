import java.util.Scanner;

public class Question49 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("sum of all odd numbers in even columns  in a 2-d araay");
        int arr[][] = new int[3][4];
        int i, j;
        int sum = 0;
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
            for (j = 0; j < arr[i].length; j++) {
                if (j % 2 == 0 && arr[i][j] % 2 != 0) {
                    int n = arr[i][j];
                    sum = sum + n;

                }

            }
        }
        System.out.println("sum is: " + sum);

    }

}
