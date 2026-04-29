import java.util.Scanner;

public class Question46In {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("display the distinct number in a array");
        int arr[] = new int[5];
        int l = arr.length;
        int i;
        boolean found = false;
        int index = 0;
        int arr2[];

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
            int x = arr[i];

            for (int k = i + 1; k < l; k++) {
                if (x == arr[k]) {
                    found = true;
                }
            }
        }
        if (!found) {
            index = index + 1;
        }

        arr2 = new int[index];
        for (i = 0; i < l; i++) {
            int n = arr[i];
            for (int k = i + 1; k < l; k++) {
                if (n == arr[k]) {
                    found = true;
                }
                if (!found) {
                    arr2[index] = arr[i];
                }

            }

        }

        System.out.println("array after distinct");
        for (i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }

    }

}
