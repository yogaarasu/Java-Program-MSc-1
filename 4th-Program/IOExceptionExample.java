import java.io.*;

public class IOExceptionExample
{
    void checkOut()
    {
        try
        {
            FileOutputStream out = new FileOutputStream("Output.txt");
            out.write(50);
            out.close();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }

    void checkIn()
    {
        try
        {
            FileInputStream in = new FileInputStream("Output.txt");
            System.out.println("Data read from file" + in.read());
            in.close();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }

    static void print(Object x)
    {
        System.out.println(x);
    }

    public static void main(String[] args)
    {
        try
        {
            int d = 0;
            int a = 42 / d;
            print("This will not be printd");
        }
        catch(ArithmeticException e)
        {
            print("Division by zero");
        }

        print("After catch statement");

        IOExceptionExample ex = new IOExceptionExample();
        ex.checkOut();
        ex.checkIn();
    }
}