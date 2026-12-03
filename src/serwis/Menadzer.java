package serwis;

import java.util.Optional;
import model.Rozklad;
import wybor.WyborRozkladu;

public class Menadzer {

    private final Rejestr rejestr;
    private WyborRozkladu wybor;
    private Rozklad aktywny;

    public Menadzer(Rejestr rejestr, WyborRozkladu wybor) {
        this.rejestr = rejestr;
        this.wybor = wybor;
    }

    public void ustawWybor(WyborRozkladu wybor) {
        this.wybor = wybor;
    }

    public boolean wybierzRozklad() {
        Optional<Rozklad> wynik = wybor.wybierz(rejestr.pobierzWszystkie());
        if (wynik.isPresent()) {
            aktywny = wynik.get();
            System.out.println("\nZapisano aktywny rozklad.");
            System.out.println(aktywny.podsumowanie());
            return true;
        }
        return false;
    }

    public Optional<Rozklad> getAktywny() {
        return Optional.ofNullable(aktywny);
    }
}