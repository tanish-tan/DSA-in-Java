/*

Print the sum of first n natural numbers using recursion.

*/

import java.util.*;
import java.io.*;

public class PrintSum
{

    public static void Sum(int i, int n, int sum)
    {
        // base case
        if(i == n)
        {
            sum += i;
            System.out.print(sum);
            return;
        }

        // addition
        sum += i;
        Sum((i + 1), n, sum); // recursion
    }


    public static void main(String[] args)
    {
        int i = 1;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        Sum(1, n, 0);
    }
}
