import java.util.Scanner;

class Student {
    private int rn[];
    private String name[];
    private float p[];
    private int n;

    public Student() {
        n = 3;
        rn = new int[n];
        name = new String[n];
        p = new float[n];
    }

    public Student(int x) {
        n = x;
        rn = new int[n];
        name = new String[n];
        p = new float[n];

    }

    public void getvalues(Scanner scanner) {
        int i;
        for (i = 0; i < n; i++) {
            System.out.print("give roll no. ");
            rn[i] = scanner.nextInt();
            System.out.print("give name : ");
            scanner.nextLine();
            name[i] = scanner.nextLine();
            System.out.print("give percentage : ");
            p[i] = scanner.nextFloat();
        }
    }

    public void print() {
        int i;
        System.out.println("printing array:");
        for (i = 0; i < n; i++) {
            System.out.print(rn[i] + " ");
            System.out.print(name[i] + " ");
            System.out.print(p[i] + " ");

        }
    }

    public void record(int y) {
        int index = 0;
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (y == rn[i]) {
                index = i;
                found = true;
            }
        }
        if (found) {
            System.out.println("available");
            System.out.println(rn[index]);
            System.out.println(name[index]);
            System.out.println(p[index]);
        } else {
            System.out.println("not available");
        }

    }

    public void recordname(String z) {
        int index = 0;
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (z.equals(name[i])) {
                index = i;
                found = true;
            }
        }
        if (found) {
            System.out.println("available");
            System.out.println(rn[index]);
            System.out.println(name[index]);
            System.out.println(p[index]);
        } else {
            System.out.println("not available");
        }
    }

    public void menu(char xy) {
        int i;
        switch (xy) {
            case '1':
                System.out.println("printing all values of all arrays name,roll,%");
                for (i = 0; i < n; i++) {
                    System.out.print(rn[i] + " ");
                    System.out.print(name[i] + " ");
                    System.out.print(p[i]);
                }

                break;

            case '2':
                System.out.println("printing roll no. only");
                for (i = 0; i < n; i++) {
                    System.out.print(rn[i] + " ");
                }
                break;
            case '3':
                System.out.println("printing names only");
                for (i = 0; i < n; i++) {
                    System.out.print(name[i] + " ");
                }
                break;

            case '4':
                System.out.println("printing percentage only");
                for (i = 0; i < n; i++) {
                    System.out.print(p[i] + " ");
                }
                break;

            case '5':
                System.out.println("printing highest marks record");
                int index = 0;
                float max = p[0];
                for (i = 0; i < n; i++) {
                    if (max < p[i]) {
                        max = p[i];
                        index = i;
                    }

                }

                System.out.println("maximum marks" + max + " name:" + name[index] + " rollno,: " + rn[index]);
                break;

            default:
                System.out.println("enter valid key");
                break;
        }

    }
}

class Question91 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        Student s = new Student();
        s.getvalues(scanner);
        s.print();

        System.out.println();
        System.out.println("give array length:");
        int x = scanner.nextInt();

        Student s1 = new Student(x);
        s1.getvalues(scanner);
        s1.print();
        System.out.println();
        System.out.println("enter roll no. of student:");
        int y = scanner.nextInt();
        s1.record(y);

        System.out.println();
        System.out.println("enter name of student:");
        scanner.nextLine();
        String z = scanner.nextLine();
        s1.recordname(z);

        System.out.println("enter key 1 to 5 for desired result:");
        char xy = scanner.next().charAt(0);
        s1.menu(xy);

        while (xy != '0') {

            System.out.println();
            System.out.println("enter key 1 to 5 for desired result and 0 for break:");

            xy = scanner.next().charAt(0);
            s1.menu(xy);

        }
    }
}