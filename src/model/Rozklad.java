package model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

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
        sb.append("Poprawnosc parametrow: ").append(czyPoprawne() ? "TAK" : "NIE");
        return sb.toString();
    }
}