class Name2 {
    private String str;

    public Name2() {
        str = "SacHin";
    }

    public Name2(String str2) {
        str = str2;
    }

    public void print() {
        System.out.println("given string is: " + str);
    }

    public int count(Name2 n1) {
        int c = 0;
        int l = n1.str.length();
        int i = 0;
        for (i = 0; i < l; i++) {
            char x = n1.str.charAt(i);
            if (x >= 'a' && x <= 'z') {
                c = c + 1;
            }
        }
        return c;
    }

    public int countc(Name2 n1) {
        int c = 0;
        int l = n1.str.length();
        int i = 0;
        for (i = 0; i < l; i++) {
            char x = n1.str.charAt(i);
            if (x >= 'A' && x <= 'Z') {
                c = c + 1;
            }
        }
        return c;
    }

}

class Question86 {
    public static void main(String args[]) {
        String str2 = "GoYaL";
        Name2 n = new Name2();
        n.print();
        int x = n.count(n);
        System.out.println("count of small letters is: " + x);
        int y = n.countc(n);
        System.out.println("count of capital letters: " + y);

        Name2 n1 = new Name2(str2);
        n1.print();
        int z = n1.count(n1);
        System.out.println("count of small letters in str2: " + z);
        int a = n1.countc(n1);
        System.out.println("count of capital letters in str2: " + a);

    }

}
