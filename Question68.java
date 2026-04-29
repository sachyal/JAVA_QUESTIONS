import java.util.Scanner;

class Average {
    private int arr[];

    public void getvalue(int x[]) {
        int i;
        arr = new int[x.length];
        for (i = 0; i < x.length; i++) {
            arr[i] = x[i];

        }
    }

    public void print() {
        int i;
        System.out.println("array of Class average");
        for (i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public float average() {
        int i;
        int sum = 0;
        for (i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        float avg = sum / arr.length;
        return avg;
    }

    public int search(int b) {
        int i;
        boolean found = false;
        for (i = 0; i < arr.length; i++) {
            if (b == arr[i]) {
                found = true;

            }
        }
        if (found) {
            return 0;
        } else {
            return 1;
        }
    }

    public float maxmin() {
        int i;
        int max = arr[0];
        int min = arr[0];
        for (i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        float avg = (max + min) / 2;
        return avg;

    }

}

class Question68 {
    public static void main(String args[]) {
        System.out.println("integer array and following");
        Scanner scanner = new Scanner(System.in);
        Average a = new Average();
        System.out.println("enter length of int array");
        int l = scanner.nextInt();
        int x[] = new int[l];

        System.out.println("enter array values");
        int i;
        for (i = 0; i < x.length; i++) {
            x[i] = scanner.nextInt();
        }

        a.getvalue(x);
        a.print();
        System.out.println();
        float c = a.average();
        System.out.println("average of array is: " + c);

        System.out.println("search a int in array: ");
        int b = scanner.nextInt();
        int d = a.search(b);
        System.out.println("if integer present show 0 else 1 : " + d);

        float e = a.maxmin();
        System.out.println("max & min average of array: " + e);

    }

}
