import java.util.Scanner;

public class Question3 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("input bs and find out gs and ns ( da=15%, hra=12%, pf=8%");
        System.out.println("enter base salary");
        float bs = scanner.nextFloat();
        float da, hra, pf;
        da = 15 * bs / 100;
        hra = 12 * bs / 100;
        pf = 8 * bs / 100;

        float gs = bs + hra + da;
        System.out.println("gross salary is: " + gs);
        float ns = gs - pf;
        System.out.println("Net salary is: " + ns);

    }
}
