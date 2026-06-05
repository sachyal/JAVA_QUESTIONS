import java.util.Scanner;

class Maxmin {
    private int arr[] = new int[5];

    public Maxmin() {
        int i, j = 1;
        for (i = 0; i < 5; i++) {
            arr[i] = j;
            j = j + 1;
        }
    }

    public Maxmin(int x[]) {
        int i;
        for (i = 0; i < 5; i++) {
            arr[i] = x[i];
        }
    }

    public void print() {
        int i;
        System.out.println("given array values is: ");
        for (i = 0; i < 5; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public int maxmin() {
        int i;
        int max = arr[0];
        int min = arr[0];
        int s1 = 1;
        int s2 = 1;
        for (i = 0; i < 5; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        for (i = 1; i <= max; i++) {
            s1 = s1 * i;

        }
        for (i = 1; i <= min; i++) {
            s2 = s2 * i;

        }
        return s1 + s2;
    }

    public int power() {
        int i;
        int p = 1;
        int max = arr[0];
        int min = arr[0];
        for (i = 0; i < 5; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        for (i = 1; i <= min; i++) {
            p = p * max;

        }
        return p;
    }

    public float average() {
        int i;
        int max = arr[0];
        int min = arr[0];
        for (i = 0; i < 5; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        float avg = max + min;
        return avg / 2f;
    }

}

class Question74 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);

        Maxmin mn = new Maxmin();
        mn.print();
        int y = mn.maxmin();
        System.out.println();
        System.out.println("factorails sum of max and min is: " + y);
        int z = mn.power();
        System.out.println("max power min is: " + z);
        float a = mn.average();
        System.out.println("average of max and min is: " + a);

        int x[] = new int[5];
        System.out.println("give array values:");
        int i;
        for (i = 0; i < 5; i++) {
            x[i] = scanner.nextInt();
        }
        Maxmin mn2 = new Maxmin(x);
        mn2.print();
        int y2 = mn2.maxmin();
        System.out.println();
        System.out.println("factorails sum of max and min is: " + y2);
        int z2 = mn2.power();
        System.out.println("max power min is: " + z2);
        float a2 = mn2.average();
        System.out.println("average of max and min is: " + a2);

    }

}
