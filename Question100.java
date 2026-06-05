class Student {
    protected int rn;
    protected String name;

    public void setvalue(int x, String y) {
        rn = x;
        name = y;
    }

    public void printstudent() {
        System.out.println("roll no." + rn + " name:" + name);
    }
}

class Exam extends Student {
    protected int m1;
    protected int m2;

    public void setvalueexam(int x1, int y1) {
        m1 = x1;
        m2 = y1;
    }

    public void printexam() {
        System.out.println(m1 + " " + m2);
    }

}

class Result extends Exam {
    protected int t;

    public void setvalueresult() {
        t = m1 + m2;
    }

    public void printresult() {
        System.out.println("Result value: " + t);
    }

}

class Question100 {
    public static void main(String args[]) {
        Result r = new Result();
        r.setvalue(1, "Rohit");
        r.printstudent();

        r.setvalueexam(2, 3);
        r.printexam();

        r.setvalueresult();
        r.printresult();
    }

}
