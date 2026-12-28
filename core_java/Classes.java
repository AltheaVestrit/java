package core_java;
abstract class Car // Abstract class
{
    public abstract void drive();
}

class Wagon extends Car // Concrete class
{
    public void drive()
    {
        System.out.println("Driving...");
    }
}

public class Classes
{
    public static void main(String a[])
    {
    Car A = new Wagon();

    Car B = new Car() { // Anonymous inner class
        public void drive()
        {
            System.out.println("Racing...");
        }
    };

    A.drive();
    B.drive();
    }
    
}