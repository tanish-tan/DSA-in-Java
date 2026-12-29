import java.util.*;
import java.io.*;

public class Input
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine(); // nextLine for multiple tokens, next for one token
        System.out.println(name);

        System.out.print("Enter number: ");
        int num = sc.nextInt();
        System.out.println(num);

        System.out.print("Enter decimal: ");
        float dec = sc.nextFloat();
        System.out.println(dec);

        sc.close();
    }
}
