/*

Selection Sort

*/
import java.util.*;
import java.io.*;

public class SelectionSort
{

    public static void Selection(int[] arr)
    {
        for(int i = 0; i < (arr.length - 1); i++)
        {
            int minIndex = i;

            for(int j = i + 1; j < arr.length; j++)
            {
                if(arr[minIndex] > arr[j])
                    minIndex = j;
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        //printing
        System.out.print("Selection Array: ");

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

        // taking elements of array
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print("Enter element " + (i+1) + ": ");
            arr[i] = sc.nextInt();
        }

        Selection(arr);
    }
}
