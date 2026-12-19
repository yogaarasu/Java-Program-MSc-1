
class Stud
{
    int rno, m1, m2, m3, m4, m5, total;
    float p;

    void getdata(int r, int a, int b, int c, int d, int e)
    {
        rno = r;
        m1 = a;
        m2 = b;
        m3 = c;
        m4 = d;
        m5 = e;

        total = m1 + m2 + m3 + m4 + m5;
        p = (float) total / 5;
    }

    void display()
    {
        out("roll no:" + rno);
        out("mark1:" + m1);
        out("mark2:" + m2);
        out("mark3:" + m3);
        out("mark4:" + m4);
        out("mark5:" + m5);
        out("Total:" + total);
        out("percentage:" + p);
    }

    static void out(Object x)
    {
        System.out.println(x);
    }
}

class Result extends Stud
{
    char g;

    void grade()
    {
        if(p >= 80) g = 'O';
        else if(p >= 70) g = 'A';
        else if(p >= 60) g = 'B';
        else if(p >= 50) g = 'C';
        else g = 'F';
    }

    void displayresult()
    {
        out("grade=" + g);
    }
}

public class sinheritances
{
    public static void main(String[] args)
    {
        Result r1 = new Result();

        r1.getdata(1, 78, 89, 68, 90, 78);
        r1.display();
        r1.grade();
        r1.displayresult();
    }
}
