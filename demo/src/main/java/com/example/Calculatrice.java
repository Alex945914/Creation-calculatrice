package com.example;

public class Calculatrice {

    public  void calculer(double a, double b, int choix) {

        double som = 0;
        double diff = 0;
        double prod = 0;
        double quot = 0;

        switch (choix) {
            case 1:

                som = a + b;

                System.err.println(som);

                break;

            case 2:
                diff = a - b;
                System.err.println(diff);

                break;

            case 3:
                prod = a * b;
                System.err.println(prod);

                break;

            case 4:
                quot = a / b;
                System.err.println(quot);

                break;

            default:

                System.err.println(" entrer  un nombre entre 1 et 4");

                break;
        }

    }

}
