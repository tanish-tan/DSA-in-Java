/*

Write a program to enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered.

*/

import java.util.*;
import java.io.*;

public class DisplayNum
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int pos = 0;
        int neg = 0;
        int zero = 0;
        char choice;

        do{
            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            if(num > 0)
                pos++;

            else if(num < 0)
                neg++;

            else
                zero++;

            System.out.print("Do you wish to continue? (y | n): ");
            choice = sc.next().charAt(0);

        }while(choice == 'Y' || choice == 'y');

        System.out.println("Positive count: " + pos);
        System.out.println("Negative count: " + neg);
        System.out.println("Zero count: " + zero);

        sc.close();
    }
}
