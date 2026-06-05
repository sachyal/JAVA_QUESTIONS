import java.util.Scanner;

class StudentA {
    private int rm;
    private String name;
    private float pr;

    public StudentA() {
        rm = 0;
        name = "";
        pr = 0;
    }

    public StudentA(int x, String y, float z) {
        rm = x;
        name = y;
        pr = z;
    }

    public void print() {
        System.out.println("roll no.: " + rm + " name: " + name + " percentage: " + pr);
    }
}

class Question93 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int i, n;
        int rm;
        String name;
        float pr;
        System.out.println("no. of students of record you want to store");
        n = sc.nextInt();
        StudentA s[] = new StudentA[n];
        for (i = 0; i < n; i++) {
            System.out.println(s[i]);
        }
        for (i = 0; i < n; i++) {
            System.out.println("enter roll no. , name, percentage");
            rm = sc.nextInt();
            sc.nextLine();
            name = sc.nextLine();
            pr = sc.nextFloat();
            s[i] = new StudentA(rm, name, pr);
        }
        for (i = 0; i < n; i++) {
            s[i].print();

        }

    }

}
