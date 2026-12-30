/*

Enter 3 numbers from the user & make a function to print their average.

*/

import java.util.*;
import java.io.*;

public class AvgNumber
{

    public static float avgnum(int a, int b, int c)
    {
        float avg = (a + b + c) / 3.0f;
        return avg;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number 1: ");
        int a = sc.nextInt();

        System.out.print("Enter number 2: ");
        int b = sc.nextInt();

        System.out.print("Enter number 3: ");
        int c = sc.nextInt();

        System.out.println("The average of the three numbers is: " + avgnum(a, b, c));

        sc.close();
    }
}
