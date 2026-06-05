import java.util.Scanner;

class High {
    private int arr[] = new int[5];

    public High(int x[]) {
        int i;
        for (i = 0; i < 5; i++) {
            arr[i] = x[i];
        }
    }

    public void print() {
        int i;
        System.out.println("given array is:");
        for (i = 0; i < 5; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public void high() {
        int i;
        int temp;
        for (i = 0; i < 5; i++) {
            int j;
            for (j = 1; j < 5; j++) {
                if (arr[i] < arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }

        }
        System.out.println();
        System.out.println("three highest numbers in array are: ");
        for (i = 0; i < 3; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

class Question77 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int x[] = new int[5];
        System.out.println("enter array values");
        for (int i = 0; i < 5; i++) {
            x[i] = scanner.nextInt();
        }
        High h = new High(x);
        h.print();
        h.high();
    }

}
