/*

Write a function that calculates the Greatest Common Divisor of 2 numbers.

*/

import java.util.*;
import java.io.*;

public class GCD
{

    public static int gcd(int a, int b)
    {
        a = Math.abs(a);
        b = Math.abs(b);

        while(b != 0)
        {
            int temp = a % b;
            a = b;
            b = temp;
        }

        if(a == 1)
            System.out.println("Co-prime. ");
        return a;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.print("GCD: " + gcd(a, b));

        sc.close();
    }
}
