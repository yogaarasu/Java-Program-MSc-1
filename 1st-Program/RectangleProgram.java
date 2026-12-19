
class Rect
{
    double w, h;

    Rect()
    {
        out("Constructing Rectangle using default constructor");
        w = 10;
        h = 10;
    }

    Rect(double a, double b)
    {
        out("Constructing Rectangle using parameterized constructor");
        w = a;
        h = b;
    }

    double area()
    {
        return w * h;
    }

    static void out(Object x)
    {
        System.out.println(x);
    }
}

public class RectangleProgram
{
    public static void main(String[] args)
    {
        Rect r1 = new Rect();
        Rect r2 = new Rect(12, 15);

        Rect.out("Area is" + r1.area());
        Rect.out("Area is" + r2.area());
    }
}
