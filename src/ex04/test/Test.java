package ex04.test;

import ex04.Utility;

public class Test {
    public static void main(String[] args) {

        double[][] a = {
                {1, 2,3},
                {4, 5, 6}
        };

        double[][] b = {
                {10, 20, 30},
                {40, 50, 60}
        };

        System.out.println("Affichage :");
        Utility.affiche(a);

        System.out.println("\nRégulier ? " + Utility.regulier(a));

        System.out.println("\nSomme des lignes :");
        double[] s = Utility.sommeLignes(a);
        for (double v : s) {
            System.out.println(v);
        }

        System.out.println("\nSomme des 2 tableaux : ");
        double[][] c = Utility.somme(a, b);
        if (c != null)
            Utility.affiche(c) ;
        else System.out.print("null");

    }
}
