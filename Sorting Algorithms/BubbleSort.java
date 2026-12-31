/*

Bubble Sort

*/
import java.util.*;
import java.io.*;

public class BubbleSort
{

    public static void Bubble(int[] arr)
    {
        for(int i = 0; i < (arr.length - 1); i++)
        {
            for(int j = 0; j < (arr.length - 1 - i); j++)
            {
                if(arr[j] > arr[j + 1])
                {
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // taking size
        System.out.print("Enter the size of array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        // taking elements
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Sorted Elements: ");
        Bubble(arr);

        sc.close();
    }
}
