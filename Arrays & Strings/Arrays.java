/*

Take an array as an input from the user. Search for a given number x and print the index
at which it occurs.

*/

import java.util.*;
import java.io.*;

public class Arrays
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Size of array: ");
        int n  = sc.nextInt();

        int[] num = new int[n];

        for(int i = 0; i < n; i++)
        {
            System.out.print("Enter number " + (i + 1) + ": ");
            num[i] = sc.nextInt();
        }

        System.out.print("Enter the number you want to search: ");
        int search = sc.nextInt();

        for(int i = 0; i < num.length; i++) // array length by .length
        {
            if(num[i] == search)
            {
                System.out.print(search + " exists at index " + i + "");
                return;
            }

            else
                continue;
        }

        System.out.print("Array does not have the number " + search + ".");

        sc.close();
    }

}
