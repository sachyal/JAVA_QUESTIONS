import java.util.Scanner;

class Array2 {
    private int arr[] = new int[5];

    public Array2() {
        int i, j = 1;
        for (i = 0; i < 5; i++) {
            arr[i] = j;
            j = j + 1;

        }
    }

    public Array2(int x[]) {
        int i;
        for (i = 0; i < 5; i++) {
            arr[i] = x[i];
        }
    }

    public void print() {
        int i;
        System.out.println("given array is: ");
        for (i = 0; i < 5; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public int mini() {
        int i;
        int min = arr[0];
        for (i = 0; i < 5; i++) {
            if (min > arr[i]) {
                min = arr[i];
            }

        }
        return min;
    }
}

class Question73 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int x[] = new int[5];
        System.out.println("give array values: ");
        int i;
        for (i = 0; i < 5; i++) {
            x[i] = scanner.nextInt();
        }
        Array2 a = new Array2();
        a.print();
        int y = a.mini();
        System.out.println("min in a array is: " + y);

        Array2 a1 = new Array2(x);

        a1.print();
        int z = a1.mini();
        System.out.println("min in a given array is: " + z);

    }

}
