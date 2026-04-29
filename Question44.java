import java.util.Scanner;

public class Question44 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("search a no. in array");
        int arr[] = new int[5];
        int l = arr.length;
        int i;
        int index = 1;
        boolean found = false;
        System.out.println("enter the number you want to search in a array");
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
            if (n == arr[i]) {
                index = index + i;
                found = true;

            }

        }

        if (found) {
            System.out.println("number is present at index: " + index);
        } else {
            System.out.println("number is not found");
        }

        scanner.close();

    }

}
