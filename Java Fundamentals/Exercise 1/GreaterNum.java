/*

Write a function which takes in 2 numbers and returns the greater of those two

*/

import java.util.*;
import java.io.*;

public class GreaterNum
{

    public static String Greater(int a, int b)
    {
        if(a == b)
            return "Both numbers are equal.";

        if(a > b)
            return a + " is greater.";

        else
            return b + " is greater.";
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number 1: ");
        int a = sc.nextInt();

        System.out.print("Enter number 2: ");
        int b = sc.nextInt();

        System.out.print(Greater(a, b));

        sc.close();
    }
}
