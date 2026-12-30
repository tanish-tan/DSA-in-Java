/*

Write a function that takes in age as input and returns if that person is eligible to vote or not. A person of age > 18 is eligible to vote.

*/

import java.util.*;
import java.io.*;

public class AgeChecker
{
    public static String AgeCheck(int age)
    {
        if(age >= 18)
            return "Eligible to vote.";

        if(age < 18)
            return "Ineligible to vote.";
            
        return "Invalid Input";
    }


    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print(AgeCheck(age));

        sc.close();
    }
}
