interface Exam
{
    void percent_cal();
}

class Student
{
    String name;
    int roll_no, m1, m2;

    Student(String n, int r, int a, int b)
    {
        name = n;
        roll_no = r;
        m1 = a;
        m2 = b;
    }

    void display()
    {
        System.out.println();
        System.out.print(roll_no + "\t\t" + name);
        System.out.print("\t" + m1);
        System.out.print("\t" + m2);
    }
}

class Result extends Student implements Exam
{
    Result(String n, int r, int a, int b)
    {
        super(n, r, a, b);
    }

    public void percent_cal()
    {
        int total = m1 + m2;
        float p = total * 100 / 200;
        System.out.print("\t" + p + "%");
    }
}

public class MultipleInh
{
    static void out(Object x)
    {
        System.out.print(x);
    }

    public static void main(String[] args)
    {
        Result r1 = new Result("Anu", 1, 93, 84);
        Result r2 = new Result("Banu", 2, 95, 80);

        out("Roll No.\tName \tMark1\tMark2\tPercentage");

        r1.display();
        r1.percent_cal();

        r2.display();
        r2.percent_cal();
    }
}