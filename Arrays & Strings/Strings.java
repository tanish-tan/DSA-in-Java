/*

Basics of strings.

-Reading multiple tokens till new line.
-Concatenation
-charAt()
-Comparison
-Substring

** Strings are immutable --> cannot be changed as such, are fixed.

*/

import java.util.*;
import java.io.*;

public class Strings
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        // String name = sc.next();
        // System.out.println("Your name is: " + name + "\n");

        // String fullname = sc.nextLine(); //multiple tokens till new line
        // System.out.println("Your full name is " + fullname);

        String firstname = "Tony";
        String lastname = "Stark";

        //Concatenation
        String FullName = firstname + "@" + lastname;
        System.out.println(FullName);
        System.out.println(FullName.length()); // .length() for length of string

        //charAt()
        for(int i = 0; i < FullName.length(); i++)
        {
            System.out.println(FullName.charAt(i)); // gets char at i index
        }

        //Comparison
        String name1 = "Tony";
        String name2 = "Tony";

        // s1 > s2 --> +ve value
        // s1 = s2 --> 0
        // s1 < s2 --> -ve value

        if(name1.compareTo(name2) == 0)
            System.out.println("Strings are equal.");

        else
            System.out.println("Strings are not equal.");

        if(name1 == name2) // better to use this for now
            System.out.println("Strings are equal.");

        else
            System.out.println("Strings are not equal.");

        // two different objects, not equal.
        if(new String("Tony") == new String("Tony"))
            System.out.println("Strings are equal.");

        else
            System.out.println("Strings are not equal.");

        //Substring
        String sentence = "My name is Tony";
        String sub = sentence.substring(0, 11);

        System.out.println(sub);

        sc.close();
    }
}
