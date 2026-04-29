import java.util.Scanner;

public class Question40 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("sum of all even nos at odd indexes");
        int arr[] = new int[5];
        int l = arr.length;
        int i;
        int sum = 0;
        System.out.println("enter array values");
        for (i = 0; i < l; i++) {
            arr[i] = scanner.nextInt();
        }
        System.out.println("given array");
        for (i = 0; i < l; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        for (i = 1; i < l; i++) {
            if (i % 2 != 0) {
                int n = arr[i];
                if (n % 2 == 0) {
                    sum = sum + n;
                }

            }

        }
        if (sum == 0) {
            System.out.println("no value is even at odd index");
        } else {
            System.out.println("sum of even numbers at odd index is: " + sum);
        }
        scanner.close();

    }

}
