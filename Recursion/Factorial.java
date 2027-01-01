/*

Print factorial of n using recursion.

*/

import java.util.*;
import java.io.*;

public class Factorial
{
    public static int Fact(int n)
    {
        if(n < 0)
            throw new IllegalArgumentException("n is negative.");

        if(n == 0 || n == 1)
            return 1;

            return n * Fact(n - 1);
    }


    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.print(Fact(n));

        sc.close();
    }
}
