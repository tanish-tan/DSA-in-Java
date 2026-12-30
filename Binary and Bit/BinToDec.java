/*

Convert a given decimal number to binary.

*/

import java.util.*;
import java.io.*;

public class BinToDec
{

    public static String toBinary(int dec)
    {
        if(dec == 0)
            return "0";

        StringBuilder bits = new StringBuilder();
        int current = Math.abs(dec); // to avoid negative remainders

        while(current > 0)
        {
            int rem = current % 2;
            bits.append(rem);
            current = current / 2;
        }

        if(dec < 0)
            bits.append("-"); // 1 for negative representation in bits.

        System.out.print("Binary: ");
        return bits.reverse().toString();
    }


    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a decimal: ");
        int dec = sc.nextInt();
        System.out.println(toBinary(dec));

        sc.close();
    }
}
