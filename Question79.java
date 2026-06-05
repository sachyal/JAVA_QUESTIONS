import java.util.Scanner;

class Swap {
    private String str;
    private String str2;
    private String str3;

    public Swap(String x, String y, String z) {
        str = x;
        str2 = y;
        str3 = z;
    }

    public void print() {
        System.out.println("String first: " + str);
        System.out.println("String second: " + str2);
        System.out.println("String third: " + str3);
    }

    public void swap() {
        String temp;
        temp = str;
        str = str2;
        str2 = str3;
        str3 = temp;
        System.out.println("value of string first after swap with str2: " + str);
        System.out.println("value of string second after swap with str3: " + str2);
        System.out.println("value of string third after swap with str1: " + str3);

    }
}

class Question79 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter value of string first");
        String x = scanner.nextLine();
        String y = scanner.nextLine();
        String z = scanner.nextLine();

        Swap s = new Swap(x, y, z);
        s.print();
        s.swap();

    }

}
