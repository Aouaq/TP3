package ex03;

import java.util.Arrays;
import java.util.Scanner;

public class OddToSquare {

    public static int[] N_OddNumbers(int n){
        int[] oddnums=new int[n];
        int count =0;
        int i = 0;
        while (count < n){
            if(i % 2 == 1){
                oddnums[count] = i;
                count++;
            }
            i++;
        }
        return oddnums;
    }

    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);

        System.out.print("Combien de valeurs : ");
        int n = sc.nextInt();
        int[] N_OddNumber = N_OddNumbers(n);

        for (int odd : N_OddNumber){
            System.out.println( odd + " a pour carre " + Math.round(Math.pow(odd , 2)) );
        }
    }
}
