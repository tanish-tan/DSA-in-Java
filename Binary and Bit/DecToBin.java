/*

Convert a binary input into decimal.

*/

import java.util.*;
import java.io.*;

public class DecToBin
{

    public static int toDecimal(int binary)
    {
        int decimal = 0;
        int power = 0; // start at 2^0 = 1

        while(binary > 0)
        {
            int bit = binary % 10;              // take the last bit
            decimal += bit * Math.pow(2, power); // multiply by 2^power and add
            power++;                             // move to next power of 2
            binary = binary / 10;                // drop the last bit
        }

        System.out.print("Decimal: ");
        return decimal;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter binary: ");
        int binary = sc.nextInt();

        System.out.println(toDecimal(binary));
        sc.close();
    }
}
