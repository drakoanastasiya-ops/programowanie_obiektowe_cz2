package model;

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
}