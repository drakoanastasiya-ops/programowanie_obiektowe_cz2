package model;

import java.util.Random;

public class Wykladniczy extends Rozklad {

    public static final String LAMBDA = "lambda (intensywnosc)";

    public Wykladniczy() {
        super(
            "WYKLADNICZY",
            "Rozklad wykladniczy",
            "Ciagly rozklad prawdopodobienstwa modelujacy czas miedzy kolejnymi zdarzeniami."
        );
    }

    @Override
    protected void ustawDomyslneParametry() {
        parametry.put(LAMBDA, 1.0);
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
        return 1.0 / parametry.get(LAMBDA);
    }

    @Override
    public double wariancja() {
        double lambda = parametry.get(LAMBDA);
        return 1.0 / (lambda * lambda);
    }

    @Override
    public double gestoscLubPrawdopodobienstwo(double x) {
        if (x < 0.0) {
            return 0.0;
        }
        double lambda = parametry.get(LAMBDA);
        return lambda * Math.exp(-lambda * x);
    }

    @Override
    public double[] generujProbke(int rozmiar, Random rng) {
        double lambda = parametry.get(LAMBDA);
        double[] probka = new double[rozmiar];
        for (int i = 0; i < rozmiar; i++) {
            double u = 1.0 - rng.nextDouble();
            probka[i] = -Math.log(u) / lambda;
        }
        return probka;
    }
}