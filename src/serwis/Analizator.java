package serwis;

import java.util.Random;
import model.Rozklad;

public class Analizator {

    public String porownajTeorieZProbka(Rozklad rozklad, int rozmiarProbki, Random rng) {
        double[] probka = rozklad.generujProbke(rozmiarProbki, rng);

        double suma = 0.0;
        for (double wartosc : probka) {
            suma += wartosc;
        }
        double sredniaProbkowa = suma / rozmiarProbki;

        double sumaKwadratowOdchylen = 0.0;
        for (double wartosc : probka) {
            double roznica = wartosc - sredniaProbkowa;
            sumaKwadratowOdchylen += roznica * roznica;
        }
        double wariancjaProbkowa = rozmiarProbki > 1 ? sumaKwadratowOdchylen / (rozmiarProbki - 1) : 0.0;

        double eTeoretyczne = rozklad.wartoscOczekiwana();
        double varTeoretyczna = rozklad.wariancja();

        StringBuilder sb = new StringBuilder();
        sb.append("\n--- Porownanie teorii z probka (n = ").append(rozmiarProbki).append(") ---\n");
        sb.append(String.format("Teoretyczne E[X]: %.4f | Srednia z probki: %.4f (blad: %.4f)%n",
            eTeoretyczne, sredniaProbkowa, Math.abs(eTeoretyczne - sredniaProbkowa)));
        sb.append(String.format("Teoretyczna Var(X): %.4f | Wariancja z probki: %.4f (blad: %.4f)",
            varTeoretyczna, wariancjaProbkowa, Math.abs(varTeoretyczna - wariancjaProbkowa)));
        return sb.toString();
    }
}