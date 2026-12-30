// Print the sum of n natural numbers using loops.

import java.util.*;
import java.io.*;

public class Loops
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n to know the sum of 'n' natural numbers: ");
        int n = sc.nextInt();
        int sum = 0;

        System.out.println(Sum(n, sum));

        sc.close();
    }

    public static int Sum(int n, int sum)
    {

        for(int i = 1; i <= n; i++)
            sum += i;

        return sum;
    }
}
