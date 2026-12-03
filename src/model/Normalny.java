package model;

import java.util.Random;

public class Normalny extends Rozklad {

    public static final String MU = "mu (srednia)";
    public static final String SIGMA = "sigma (odchylenie standardowe)";

    public Normalny() {
        super(
            "NORMALNY",
            "Rozklad normalny",
            "Ciagly rozklad prawdopodobienstwa symetryczny wzgledem sredniej mu."
        );
    }

    @Override
    protected void ustawDomyslneParametry() {
        parametry.put(MU, 0.0);
        parametry.put(SIGMA, 1.0);
    }

    @Override
    public boolean czyPoprawne() {
        Double mu = parametry.get(MU);
        Double sigma = parametry.get(SIGMA);
        return mu != null && sigma != null && Double.isFinite(mu) && Double.isFinite(sigma) && sigma > 0.0;
    }

    @Override
    public String opisBleduParametrow() {
        return "Parametr sigma musi byc wiekszy od zera.";
    }

    @Override
    public double wartoscOczekiwana() {
        return parametry.get(MU);
    }

    @Override
    public double wariancja() {
        double sigma = parametry.get(SIGMA);
        return sigma * sigma;
    }

    @Override
    public double gestoscLubPrawdopodobienstwo(double x) {
        double mu = parametry.get(MU);
        double sigma = parametry.get(SIGMA);
        double z = (x - mu) / sigma;
        return Math.exp(-0.5 * z * z) / (sigma * Math.sqrt(2.0 * Math.PI));
    }

    @Override
    public double[] generujProbke(int rozmiar, Random rng) {
        double mu = parametry.get(MU);
        double sigma = parametry.get(SIGMA);
        double[] probka = new double[rozmiar];
        for (int i = 0; i < rozmiar; i++) {
            probka[i] = mu + sigma * rng.nextGaussian();
        }
        return probka;
    }
}