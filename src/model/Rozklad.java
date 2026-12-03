package model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

public abstract class Rozklad {

    private final String kod;
    private final String nazwa;
    private final String opis;
    protected final Map<String, Double> parametry = new LinkedHashMap<>();

    protected Rozklad(String kod, String nazwa, String opis) {
        this.kod = kod;
        this.nazwa = nazwa;
        this.opis = opis;
        ustawDomyslneParametry();
    }

    protected abstract void ustawDomyslneParametry();

    public abstract boolean czyPoprawne();

    public abstract String opisBleduParametrow();

    public abstract double wartoscOczekiwana();

    public abstract double wariancja();

    public double odchylenieStandardowe() {
        return Math.sqrt(wariancja());
    }

    public abstract double gestoscLubPrawdopodobienstwo(double x);

    public abstract double[] generujProbke(int rozmiar, Random rng);

    public boolean ustawParametr(String klucz, double wartosc) {
        if (!parametry.containsKey(klucz) || !Double.isFinite(wartosc)) {
            return false;
        }
        double poprzednia = parametry.get(klucz);
        parametry.put(klucz, wartosc);
        if (!czyPoprawne()) {
            parametry.put(klucz, poprzednia);
            return false;
        }
        return true;
    }

    public String getKod() {
        return kod;
    }

    public String getNazwa() {
        return nazwa;
    }

    public String getOpis() {
        return opis;
    }

    public Map<String, Double> getParametry() {
        return Collections.unmodifiableMap(parametry);
    }

    public String podsumowanie() {
        StringBuilder sb = new StringBuilder();
        sb.append("Wybrany rozklad: ").append(nazwa).append(" [").append(kod).append("]\n");
        sb.append("Opis: ").append(opis).append("\n");
        sb.append("Parametry:\n");
        for (Map.Entry<String, Double> e : parametry.entrySet()) {
            sb.append("  - ").append(e.getKey()).append(" = ").append(e.getValue()).append("\n");
        }
        if (czyPoprawne()) {
            sb.append(String.format("Wartosc oczekiwana E[X]: %.4f%n", wartoscOczekiwana()));
            sb.append(String.format("Wariancja Var(X): %.4f%n", wariancja()));
            sb.append(String.format("Odchylenie standardowe SD(X): %.4f", odchylenieStandardowe()));
        } else {
            sb.append("Blad parametrow: ").append(opisBleduParametrow());
        }
        return sb.toString();
    }
}