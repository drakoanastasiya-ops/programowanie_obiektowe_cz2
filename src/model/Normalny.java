package model;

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
}