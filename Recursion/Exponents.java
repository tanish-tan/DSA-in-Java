/*

Print (x^n) recursively. (stack height = n) and then for (stack height = logn)

*/
import java.util.*;
import java.io.*;

public class Exponents
{
    public static int calcPow(int x, int n)
    {
        if(n == 0)
            return 1;

        if(x == 0)
            return 0;

        int xPownm1 = calcPow(x, n - 1);
        return x * xPownm1;
    }

    public static int calcPowLog(int x, int n)
    {
        if(n == 0)
            return 1;

        if(x == 0)
            return 0;

        if(n % 2 == 0) // n is even
            return calcPowLog(x, n/2) * calcPowLog(x, n/2);

        else // n is odd
            return calcPowLog(x, n/2) * calcPowLog(x, n/2) * x;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = sc.nextInt();

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.println(calcPow(x, n) + " Stack Height: (n)");

        System.out.println(calcPowLog(x, n) + " Stack Height: (logn)");

        sc.close();
    }
}
