import java.util.Scanner;

public class Question41 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("average of palindrome numbers in a array");
        int arr[] = new int[5];
        int l = arr.length;
        int i;
        int sum = 0;
        boolean palin = false;
        int c = 0;
        int avg = 0;
        System.out.println("enter array values");
        for (i = 0; i < l; i++) {
            arr[i] = scanner.nextInt();
        }
        System.out.println("given array");
        for (i = 0; i < l; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        for (i = 0; i < l; i++) {
            int n = arr[i];
            int j;
            int vn = 0;
            for (j = n; j > 0; j = j / 10) {
                vn = vn * 10 + j % 10;

            }
            if (vn == n) {
                sum = sum + n;
                c = c + 1;
                palin = true;

            }

        }

        if (palin) {
            System.out.println("avg of palidrome numbers in a array: " + sum / c);
        } else {
            System.out.println("there no  palidrome numbers in a array so avg: " + avg);
        }
        scanner.close();

    }

}
