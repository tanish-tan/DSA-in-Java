/*

Convert a binary input into decimal.

*/
import java.util.*;
import java.io.*;

public class DecToBin
{

    public static String toDecimal(String binary)
    {
        if(binary == 0)
            return "0";

        while(binary > 0)
        {
            int temp = binary % 10;
            
        }
        
    }
    
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a binary: ");
        String binary = sc.nextLine();
        System.out.println(toDecimal(binary));

        sc.close();
    }
}