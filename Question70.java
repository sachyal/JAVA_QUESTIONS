import java.util.Scanner;

class Name {
    private String str[];

    public void getvalue(String x[]) {
        str = new String[x.length];
        int i;
        for (i = 0; i < x.length; i++) {
            str[i] = x[i];
        }

    }

    public void print() {
        int i;
        System.out.println("array of name class");
        for (i = 0; i < str.length; i++) {
            System.out.println(str[i]);
        }
    }

    public boolean search(String str2) {
        int i;
        for (i = 0; i < str.length; i++) {
            if (str2.equals(str[i])) {
                return true;
            }
        }
        return false;
    }

    public void capital() {
        System.out.println("Names starting with 'A':");
        for (int i = 0; i < str.length; i++) {
            if (str[i].charAt(0) == 'A') {
                System.out.print(str[i] + " ");
            }
        }
        System.out.println();
    }

    public void number() {
        int i;
        int s = 0;
        for (i = 0; i < str.length; i++) {
            int l = str[i].length();
            s = s + l;
        }

        System.out.println("totals number of characters present in string array: " + s);
    }

}

class Question70 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("String program in class palin");
        System.out.println("enter string array length");
        int l = scanner.nextInt();
        String x[] = new String[l];
        int i;
        System.out.println("enter string array values");
        scanner.nextLine();
        for (i = 0; i < l; i++) {
            x[i] = scanner.nextLine();
        }
        Name n = new Name();
        n.getvalue(x);
        n.print();
        System.out.println("enter String value for search");
        String str2 = scanner.nextLine();
        boolean y = n.search(str2);
        System.out.println("if name  available in String array show true else false: " + y);

        n.capital();

        n.number();

    }

}
