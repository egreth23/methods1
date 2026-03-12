public class Main
{
    public static void main(String[] args)
    {
        int result = twoNumbers(2, 3, 4);
        System.out.println("The result is " + result);
    }

    // This method requires 3 integers and returns 1 integer
    public static int twoNumbers(int valueA, int valueB, int valueC)
    {
        int sum = (valueA + valueB) * valueC;
        return sum;
    }
}
