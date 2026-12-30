/*

Write a function to print the sum of all odd numbers from 1 to n.

*/

import java.util.*;
import java.io.*;

public class OddSum
{
    public static int OddNum(int n)
    {
        int sum = 0;
        for(int i = 1; i <= n; i += 2)
        {
            sum += i;
        }

        return sum;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n to print the sum of all odd numbers from 1 to n: ");
        int n = sc.nextInt();

        System.out.print("The sum of odd numbers from " + n + " to 1 is: " + OddNum(n));

        sc.close();
    }
}
