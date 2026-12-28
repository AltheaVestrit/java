package core_java;
class A
{
    public void show()
    {
        System.out.println("In A");
    }
}

class B extends A
{
    public void show()
        {
            System.out.println("In B");
        }
}

class C extends A
{

}


public class Polymorphism
{
    public static void main(String a[])
    {
        // object type is of superclass, but class is of subclass
        A obj = new B();
        obj.show();
    }
}