import java.util.Scanner;

public class Question4 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("KM distance into meter,centi meter");
        System.out.println("enter first city name");
        String fc = scanner.nextLine();
        System.out.println("enter second city name");
        String sc = scanner.nextLine();
        System.out.println("enter distance b/t them in KM:");
        int d = scanner.nextInt();
        int m = 1000 * d;
        System.out.println("KM distance into meters:" + m);
        int cm = m * 100;
        System.out.println("Meter distance into Centi meter" + cm);

    }
}
