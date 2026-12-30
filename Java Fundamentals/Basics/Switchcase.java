import java.util.*;
import java.io.*;

public class Switchcase
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 1 for Hindi\nEnter 2 for French\nEnter 3 for English ");

        int button = sc.nextInt();

        System.out.println(Buttons(button));

        sc.close();
    }

    public static String Buttons(int button)
    {
        switch(button)
        {
            case 1:
                return "Namaste";

            case 2:
                return "Bonjour";

            case 3:
                return "Hello";

            default:
                return "Invalid Button";
        }
    }


}
