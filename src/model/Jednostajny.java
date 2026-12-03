package model;

import java.util.Random;

public class Jednostajny extends Rozklad {

    public static final String A = "a (dolna granica)";
    public static final String B = "b (gorna granica)";

    public Jednostajny() {
        super(
            "JEDNOSTAJNY",
            "Rozklad jednostajny ciagly",
            "Rozklad, w ktorym wszystkie wartosci z przedzialu [a, b] sa jednakowo prawdopodobne."
        );
    }

    @Override
    protected void ustawDomyslneParametry() {
        parametry.put(A, 0.0);
        parametry.put(B, 1.0);
    }

    @Override
    public boolean czyPoprawne() {
        Double a = parametry.get(A);
        Double b = parametry.get(B);
        return a != null && b != null && Double.isFinite(a) && Double.isFinite(b) && a < b;
    }

    @Override
    public String opisBleduParametrow() {
        return "Dolna granica a musi byc mniejsza od gornej granicy b.";
    }

    @Override
    public double wartoscOczekiwana() {
        return 0.5 * (parametry.get(A) + parametry.get(B));
    }

    @Override
    public double wariancja() {
        double dlugosc = parametry.get(B) - parametry.get(A);
        return (dlugosc * dlugosc) / 12.0;
    }

    @Override
    public double gestoscLubPrawdopodobienstwo(double x) {
        double a = parametry.get(A);
        double b = parametry.get(B);
        if (x < a || x > b) {
            return 0.0;
        }
        return 1.0 / (b - a);
    }

    @Override
    public double[] generujProbke(int rozmiar, Random rng) {
        double a = parametry.get(A);
        double b = parametry.get(B);
        double[] probka = new double[rozmiar];
        for (int i = 0; i < rozmiar; i++) {
            probka[i] = a + (b - a) * rng.nextDouble();
        }
        return probka;
    }
}