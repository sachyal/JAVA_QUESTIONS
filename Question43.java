import java.util.Scanner;

public class Question43 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("sorting array");
        int arr[] = new int[5];
        int l = arr.length;
        int i;

        System.out.println("enter array values");
        for (i = 0; i < l; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.println("before sorting array");
        for (i = 0; i < l; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
        for (i = 0; i < l; i++) {
            int j;
            int temp;
            for (j = i + 1; j < l; j++) {
                if (arr[i] > arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                }
            }

        }

        System.out.println("after sorting array");
        for (i = 0; i < l; i++) {
            System.out.print(arr[i] + " ");
        }
        scanner.close();

    }

}
