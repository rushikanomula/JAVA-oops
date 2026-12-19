import java.util.*;
class A extends Thread
{
    int i;

    A(int x)
    {
        i = x;
    }

    public void run()
    {
        if (i % 3 == 0 && i % 5 != 0)
            System.out.println("Fizz");
    }
}

class B extends Thread
{
    int i;

    B(int x)
    {
        i = x;
    }

    public void run()
    {
        if (i % 3 != 0 && i % 5 == 0)
            System.out.println("Buzz");
    }
}


class C extends Thread
{
    int i;

    C(int x)
    {
        i = x;
    }

    public void run()
    {
        if (i % 3 == 0 && i % 5 == 0)
            System.out.println("FizzBuzz");
    }
}

class D extends Thread
{
    int i;

    D(int x)
    {
        i = x;
    }

    public void run()
    {
        if (i % 3 != 0 && i % 5 != 0)
            System.out.println(i);
    }
}

class fizbuz{
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        for (int i = 0; i < n; i++) {
            A a=new A(i);
            B b=new B(i);
            C c=new C(i);
            D d=new D(i);

            a.start();
            a.join();
            b.start();
            b.join();
            c.start();
            c.join();
            d.start();
            d.join();
            
            
        }

    }

}