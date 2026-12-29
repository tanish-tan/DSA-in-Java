/*

Write a Java program that takes a trip distance (int km, rounded up) and a boolean isNight, then prints the fare tier:
Short trip: 0 to 2 km (inclusive) → Base fare
Standard day trip: more than 2 km up to 10 km, when isNight is false → Standard fare
Long or night trip: anything else → Surcharge fare

*/

import java.util.*;
import java.io.*;

public class Conditionals
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the distance(rounded up): ");
        int km = sc.nextInt();

        System.out.print("Night trip(true/false): ");
        boolean isNight = sc.nextBoolean();

        System.out.println(fareTier(km, isNight));

        sc.close();
    }

    public static String fareTier(int km, boolean isNight)
    {
        if(km < 0)
            throw new IllegalArgumentException("Distance cannot be negative.");

        if(km <= 2)
            return "Base Fare";

        if(km <= 10 && !isNight)
            return "Standard Fare";
    
        return "Surcharge Fare";
    }
}
