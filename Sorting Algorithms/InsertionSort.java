/*

Insertion Sort

*/
import java.util.*;
import java.io.*;

public class InsertionSort
{
    public static void insertionSort(int[] arr)
    {
        for(int i = 0; i < arr.length - 1; i++)
        {
            int key = arr[i];
            int j = i - 1;

            // Shift elements greater than key one position to the right
            while(j >= 0 && arr[j] > key)
            {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++)
        {
            System.out.print("Enter element " + (i+1) + ": ");
            arr[i] = sc.nextInt();
        }

        insertionSort(arr);

        for(int i = 0; i < arr.length; i++)
        {
            int num = arr[i];
            System.out.print(num + " ");
        }

    }
}
