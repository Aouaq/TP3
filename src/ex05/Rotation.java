package ex05;

import java.util.Arrays;
import java.util.Scanner;

public class Rotation {

    public static void rotate90ClockwiseInPlace(int[][] A){
        int N = A.length;
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                int temp = A[i][j];
                A[i][j] = A[j][i];
                A[j][i] = temp;
            }
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N / 2; j++) {
                int temp = A[i][j];
                A[i][j] = A[i][N - 1 - j];
                A[i][N - 1 - j] = temp;
            }
        }
    }

    public static void rotate90CounterClockwiseInPlace (int[][] A){

        int N = A.length;


        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N / 2; j++) {
                int temp = A[i][j];
                A[i][j] = A[i][N - 1 - j];
                A[i][N - 1 - j] = temp;
            }
        }

        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                int temp = A[i][j];
                A[i][j] = A[j][i];
                A[j][i] = temp;
            }
        }
    }

    public static void rotate180InPlace (int[][] A){

        int N = A.length;
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                int[] temp = A[i];
                A[i] = A[j];
                A[j] = temp;
            }
        }


        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N / 2; j++) {
                int temp = A[i][j];
                A[i][j] = A[i][N - 1 - j];
                A[i][N - 1 - j] = temp;
            }
        }





    }


    public static void printMatrix(int[][] A) {
        for (int[] row : A) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Entrée n: ");
        int N = sc.nextInt();

        int[][] matrix = new int[N][N];


        int n = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matrix[i][j] = ++n;
            }
        }



        /*
        System.out.println("");
        rotate90ClockwiseInPlace(matrix);
        printMatrix(matrix);
         */




            System.out.println("");
        rotate90CounterClockwiseInPlace(matrix);
        printMatrix(matrix);




        /*

        System.out.println("");
        rotate180InPlace(matrix);
        printMatrix(matrix);

         */

    }

}
