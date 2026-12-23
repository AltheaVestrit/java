class Calculator // Define class
{
    private int x;
    private int y;

    // Constructors:
    public Calculator() // default constructor
    {
        x = 12;
        y = 34;
    }

    public Calculator(int x, int y) // parametrized constructor
    {
        this.x = x;
        this.y = y;
    }

    // Getters and Setters:
    public int getX()
    {
        return this.x;
    }

    public void setX(int x)
    {
        this.x = x;
    }

    public int getY()
    {
        return this.y;
    }

    public void setY()
    {
        this.y = y;
    }

    // Some other variables / methods:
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

        // int nums[] = new int[4];
        int nums[] = {3,7,2,4};
        System.out.println(nums[0]);

        int nums1[][] = {{1,2},{3,4}};
        System.out.println(nums1[0][1]);

        int nums2[][] = new int[4][]; // jagged array: not all rows of the array have the same number of columns

        // for(int i = 0; i < nums.length; i++)
        // {
        //     System.out.println(nums[i]);
        // }

        for(int n : nums)
        {
            System.out.println(n);
        }

        String name = new String("John");
        System.out.println(name.hashCode());

        System.out.println("x is " + calc.getX());
    }
}