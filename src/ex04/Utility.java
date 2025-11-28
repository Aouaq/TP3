package ex04;

public class Utility {

    public static void affiche(double t[][]){
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                System.out.print(t[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean regulier(double t[][]){

        int taille = t[0].length;

        for (int i = 0; i < t.length; i++) {
            if (t[i].length != taille) {
                return false;
            }
        }

        return true;

    }

    public static double[] sommeLignes(double t[][]){
        double[] tabofsum = new double[t.length];

        for (int i = 0; i < t.length; i++) {
            double sum= 0.0;
            for (int j = 0; j < t[i].length; j++) {
                sum += t[i][j];
            }
            tabofsum[i]= sum;
        }

        return tabofsum;
    }

    public static double[][] somme(double[][] t1, double[][] t2){
        if (regulier(t1) && regulier(t2) && t1.length == t2.length){
            double[][] result = new double[t1.length][t1[0].length];

            for (int i = 0; i < t1.length; i++) {
                for (int j = 0; j < t1[i].length; j++) {
                    result[i][j] = t1[i][j] + t2[i][j];
                }
            }

            return result;
        }
        return null;
    }
}
