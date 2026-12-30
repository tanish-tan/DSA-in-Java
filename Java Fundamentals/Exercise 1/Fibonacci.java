/*

Write a program to print Fibonacci series of n terms where n is input by user :

*/

import java.util.*;
import java.io.*;

public class Fibonacci
{
    public static int Fib(int n)
    {
        if(n <= 0)
            return 0;

        if(n == 1)
            return 1;

        return Fib(n - 1) + Fib(n - 2);
    }


    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n to see n terms of Fibonacci series: ");
        int n = sc.nextInt();

        System.out.println("Fibonacci Series.");

        for(int i = 0; i < n; i++)
            System.out.println(Fib(i));

        sc.close();
    }
}
