package model;

import java.util.Random;

public class Poissona extends Rozklad {

    public static final String LAMBDA = "lambda (srednia liczba zdarzen)";

    public Poissona() {
        super(
            "POISSONA",
            "Rozklad Poissona",
            "Dyskretny rozklad prawdopodobienstwa opisujacy liczbe zdarzen w ustalonym przedziale."
        );
    }

    @Override
    protected void ustawDomyslneParametry() {
        parametry.put(LAMBDA, 2.0);
    }

    @Override
    public boolean czyPoprawne() {
        Double lambda = parametry.get(LAMBDA);
        return lambda != null && Double.isFinite(lambda) && lambda > 0.0;
    }

    @Override
    public String opisBleduParametrow() {
        return "Parametr lambda musi byc wiekszy od zera.";
    }

    @Override
    public double wartoscOczekiwana() {
        return parametry.get(LAMBDA);
    }

    @Override
    public double wariancja() {
        return parametry.get(LAMBDA);
    }

    @Override
    public double gestoscLubPrawdopodobienstwo(double x) {
        if (x < 0.0 || x != Math.floor(x)) {
            return 0.0;
        }
        int k = (int) x;
        double lambda = parametry.get(LAMBDA);
        double logPmf = -lambda + k * Math.log(lambda) - logSilnia(k);
        return Math.exp(logPmf);
    }

    private double logSilnia(int n) {
        double suma = 0.0;
        for (int i = 2; i <= n; i++) {
            suma += Math.log(i);
        }
        return suma;
    }

    @Override
    public double[] generujProbke(int rozmiar, Random rng) {
        double lambda = parametry.get(LAMBDA);
        double[] probka = new double[rozmiar];
        for (int i = 0; i < rozmiar; i++) {
            probka[i] = losujPoissona(lambda, rng);
        }
        return probka;
    }

    private int losujPoissona(double lambda, Random rng) {
        if (lambda < 30.0) {
            double granica = Math.exp(-lambda);
            int k = 0;
            double iloczyn = 1.0;
            do {
                k++;
                iloczyn *= rng.nextDouble();
            } while (iloczyn > granica);
            return k - 1;
        }
        // Dla duzych lambda przyblizenie normalne zaokraglone do >= 0
        double wartosc = Math.round(lambda + Math.sqrt(lambda) * rng.nextGaussian());
        return (int) Math.max(0.0, wartosc);
    }
}