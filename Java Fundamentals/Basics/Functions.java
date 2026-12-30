/*

make a function to add two numbers and return the sum.

*/

import java.util.*;
import java.io.*;

public class Functions
{
    public static int calculateSum(int a, int b)
    {
        int sum = (a + b);
        return sum;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number 1: ");
        int a = sc.nextInt();

        System.out.print("Enter number 2: ");
        int b = sc.nextInt();

        System.out.println("The sum of "+  a + " and " + b + " is: " + calculateSum(a,b));

        sc.close();
    }
}
