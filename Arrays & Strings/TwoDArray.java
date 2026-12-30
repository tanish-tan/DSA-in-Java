/*

Take user input for two 2D Arrays and add them and display the output.

*/

import java.util.*;
import java.io.*;

public class TwoDArray
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter the number of columns: ");
        int cols = sc.nextInt();

        int[][] matA = new int[rows][cols];
        int[][] matB = new int[rows][cols];
        int[][] matC = new int[rows][cols];


        //matrix A input
        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                System.out.print("Enter element for matrix A: ");
                matA[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        //matrix B input
        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                System.out.print("Enter element for matrix B: ");
                matB[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        //addition
        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                matC[i][j] = matA[i][j] + matB[i][j];
            }
        }

        //output

        System.out.println("Addition of both matrices: ");
        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                System.out.print(matC[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
