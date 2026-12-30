/*

Two numbers are entered by the user, x and n. Write a function to find the value of one number raised to the power of another i.e. xn.

*/

import java.util.*;
import java.io.*;

public class Exponents
{

    public static double Exponent(int x, int a)
    {
        return Math.pow(x, a);
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int x = sc.nextInt();

        System.out.print("Enter an exponent: ");
        int a = sc.nextInt();

        System.out.print("Answer: " + Exponent(x, a));

        sc.close();
    }
}
