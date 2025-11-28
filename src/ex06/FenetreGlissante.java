package ex06;

import java.util.Scanner;

public class FenetreGlissante {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrée n: ");
        int n = sc.nextInt();

        System.out.print("Entrée k: ");
        int k = sc.nextInt();

        int[] T = new int[n];
        for (int i = 0; i < n; i++) {
            T[i] = sc.nextInt();
        }

        final int MAXV = 100000;
        int[] freq = new int[MAXV + 1]; // frequency array
        int distinct = 0;

        for (int i = 0; i < k; i++) {
            freq[T[i]]++;
            if (freq[T[i]] == 1) {
                distinct++;
            }
        }

        System.out.print(distinct);

        for (int i = k; i < n; i++) {
            int out = T[i - k];
            freq[out]--;
            if (freq[out] == 0) {
                distinct--;
            }

            int in = T[i];
            freq[in]++;
            if (freq[in] == 1) {
                distinct++;
            }

            System.out.print(" " + distinct);
        }

        System.out.println();
        sc.close();

    }

}
