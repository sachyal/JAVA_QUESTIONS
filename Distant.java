import java.util.Scanner;

public class Distant {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Program to Distinct an Array");

        int arr[] = new int[5];
        int l = arr.length;

        System.out.println("Give array its values:");
        for (int i = 0; i < l; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.println("Given array:");
        for (int i = 0; i < l; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // Build distinct array
        int[] arr2 = new int[l];
        int size = 0;

        for (int i = 0; i < l; i++) {
            boolean duplicate = false;
            for (int j = 0; j < size; j++) {
                if (arr[i] == arr2[j]) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                arr2[size] = arr[i];
                size++;
            }
        }

        System.out.println("Array after distinction:");
        for (int i = 0; i < size; i++) {
            System.out.print(arr2[i] + " ");
        }
    }
}
