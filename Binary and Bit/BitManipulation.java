/*

Bit Manipulation
-Get bit --> gets position at a particular index (AND)
-Set bit --> sets the particular position as 1. (OR)
-Clear bit --> sets the particular position as 0. (AND with NOT)

*/

import java.util.*;
import java.io.*;

public class BitManipulation
{
    public static void main(String[] args)
    {
        int n = 5; // 0101
        int pos  = 1;
        int bitMask = 1 << pos;

        // get bit (AND operation) gets the position at a particular index
        if((bitMask & n) == 0)
            System.out.println("Bit at position " + pos + " is zero.");

        else
            System.out.println("Bit at position " + pos + " is one.");

        // set bit (OR operation) sets the position as 1 at a particular index
        int newNum = (bitMask | n);
        System.out.println(newNum);

        // clear bit (AND operation with NOT of the number) // clears the position as 0 at a particular index
        // First take out the NOT of the number and then AND it with the original number.
        int pos2 = 2;
        int notbitMask = ~(bitMask);

        int newNumber = (notbitMask & n);
        System.out.println(newNumber);

    }

}
