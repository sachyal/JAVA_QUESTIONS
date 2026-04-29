import java.util.Scanner;

public class Question45 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("way to delete a number from array");
        int arr[] = new int[5];
        int l = arr.length;
        int i;
        int index = 0;
        int arr2[];
        boolean found = false;
        System.out.println("enter the number you want to delete from array");
        int n = scanner.nextInt();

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
            if (arr[i] != n) {
                index = index + 1;

            } else {
                found = true;
            }

        }
        arr2 = new int[index];
        int j = 0;
        for (i = 0; i < l; i++) {
            if (arr[i] != n) {
                arr2[j] = arr[i];
                j = j + 1;
            }
        }
        if (!found) {
            System.out.println(" number not found in array ");

        } else {
            System.out.println("array after deletion");
            for (i = 0; i < arr2.length; i++) {
                System.out.print(arr2[i] + " ");
            }
        }

        scanner.close();

    }

}
