package model;

import java.util.Random;

public class Dwumianowe extends Rozklad {

    public static final String N = "n (liczba prob)";
    public static final String P = "p (prawdopodobienstwo sukcesu)";

    public Dwumianowe() {
        super(
            "DWUMIANOWE",
            "Rozklad dwumianowy",
            "Dyskretny rozklad prawdopodobienstwa opisujacy liczbe sukcesow w n niezaleznych probach."
        );
    }

    @Override
    protected void ustawDomyslneParametry() {
        parametry.put(N, 10.0);
        parametry.put(P, 0.5);
    }

    @Override
    public boolean czyPoprawne() {
        Double n = parametry.get(N);
        Double p = parametry.get(P);
        if (n == null || p == null || !Double.isFinite(n) || !Double.isFinite(p)) {
            return false;
        }
        boolean liczbaProbPoprawna = n > 0.0 && n == Math.floor(n);
        boolean prawdopodobienstwoPoprawne = p >= 0.0 && p <= 1.0;
        return liczbaProbPoprawna && prawdopodobienstwoPoprawne;
    }

    @Override
    public String opisBleduParametrow() {
        return "Parametr n musi byc liczba calkowita > 0, a p musi nalezec do przedzialu [0, 1].";
    }

    @Override
    public double wartoscOczekiwana() {
        return parametry.get(N) * parametry.get(P);
    }

    @Override
    public double wariancja() {
        double n = parametry.get(N);
        double p = parametry.get(P);
        return n * p * (1.0 - p);
    }

    @Override
    public double gestoscLubPrawdopodobienstwo(double x) {
        if (x < 0.0 || x != Math.floor(x)) {
            return 0.0;
        }
        int k = (int) x;
        int n = parametry.get(N).intValue();
        double p = parametry.get(P);
        if (k > n) {
            return 0.0;
        }
        if (p == 0.0) {
            return k == 0 ? 1.0 : 0.0;
        }
        if (p == 1.0) {
            return k == n ? 1.0 : 0.0;
        }
        double logSymbol = logSilnia(n) - logSilnia(k) - logSilnia(n - k);
        double logPmf = logSymbol + k * Math.log(p) + (n - k) * Math.log(1.0 - p);
        return Math.exp(logPmf);
    }

    private double logSilnia(int m) {
        double suma = 0.0;
        for (int i = 2; i <= m; i++) {
            suma += Math.log(i);
        }
        return suma;
    }

    @Override
    public double[] generujProbke(int rozmiar, Random rng) {
        int n = parametry.get(N).intValue();
        double p = parametry.get(P);
        double[] probka = new double[rozmiar];
        for (int i = 0; i < rozmiar; i++) {
            int sukcesy = 0;
            for (int j = 0; j < n; j++) {
                if (rng.nextDouble() < p) {
                    sukcesy++;
                }
            }
            probka[i] = sukcesy;
        }
        return probka;
    }
}