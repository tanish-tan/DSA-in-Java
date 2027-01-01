/*

Print Fibonacci sequence till nth term.

*/

import java.util.*;
import java.io.*;

public class Fibonacci
{

    public static int Fib(int n)
    {
        if(n == 0)
            return 0;

        if(n == 1)
            return 1;

        return Fib(n - 2) + Fib(n - 1);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for(int i = 0; i <= n; i++)
             System.out.print(Fib(i) + (i < n ? " " : ""));

        System.out.println();

        sc.close();
    }
}
