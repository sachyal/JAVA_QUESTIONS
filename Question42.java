import java.util.Scanner;

public class Question42 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("to find min and max in a array");
        int arr[] = new int[5];
        int l = arr.length;
        int i;

        System.out.println("enter array values");
        for (i = 0; i < l; i++) {
            arr[i] = scanner.nextInt();
        }

        int max = arr[0];
        int min = arr[0];

        System.out.println("given array");
        for (i = 0; i < l; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        for (i = 0; i < l; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
            if (min > arr[i]) {
                min = arr[i];
            }

        }

        System.out.println("max in a array: " + max);

        System.out.println("min in a array: " + min);

        scanner.close();

    }

}
