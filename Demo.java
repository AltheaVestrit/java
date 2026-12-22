class Calculator // Define class
{
    int a; // Variable

    public int add(int n1, int n2) // Method
    // public -> accessible outside of class
    // int -> data type of return value
    {
        System.out.println("in add method");

        if(n1 > 2)
            System.out.println("n1 is big");
    
        // int r = n1 + n2;
        // return r;

        return n1 + n2;
    }

    public int add(int n1, int n2, int n3)
    {
        return n1 + n2 + n3;
    }

    public double add(double n1, int n2)
    {
        return n1 + n2;
    }
}

public class Demo
{
    public static void main(String a[])
    {
        Calculator calc = new Calculator(); // new object of class Calculator

        int result = calc.add(4, 5); // call object method

        System.out.println(result);
    }
}