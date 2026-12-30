/*

Write a function that takes in the radius as input and returns the circumference of a circle

*/

import java.util.*;
import java.io.*;

public class Circumference
{

    public static double Circum(float radius)
    {
        return Math.PI * radius * 2.0f;
    }


    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        float radius = sc.nextFloat();

        System.out.printf("The circumference with radius " + radius + " is: %.3f units\n", Circum(radius));

        sc.close();
    }
}
