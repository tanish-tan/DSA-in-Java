/*

* * * *
* * *
* *
*

*/

import java.util.*;
import java.io.*;

public class pattern4
{
    public static void main(String args[])
    {
        int n = 4;
        int m = 4;

        for(int i = 1; i <= n; i++) // my method
        {
            for(int j = m - i; j >= 0; j--)
            {
                System.out.print(" * ");
            }

            System.out.println();
        }

        System.out.println("Alternative Method:");

        for(int i = n; i >= 0; i--)
        {
            for(int j = 1; j <= i; j++)
            {
                System.out.print(" * ");
            }

            System.out.println();
        }
    }
}
