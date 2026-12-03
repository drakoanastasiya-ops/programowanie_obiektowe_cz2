package wybor;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Scanner;
import model.Rozklad;

public class WyborPoNazwie implements WyborRozkladu {

    private final Scanner scanner;

    public WyborPoNazwie(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Optional<Rozklad> wybierz(List<Rozklad> rozklady) {
        if (rozklady.isEmpty()) {
            System.out.println("Brak dostepnych rozkladow.");
            return Optional.empty();
        }

        System.out.println("\n--- Wybor po kodzie lub nazwie ---");
        System.out.println("Dostepne kody: NORMALNY, JEDNOSTAJNY, WYKLADNICZY, POISSONA, DWUMIANOWE");
        System.out.print("Podaj kod lub fragment nazwy: ");
        String szukane = scanner.nextLine().trim().toLowerCase(Locale.ROOT);

        if (szukane.isEmpty()) {
            System.out.println("Nie podano wartosci.");
            return Optional.empty();
        }

        for (Rozklad r : rozklady) {
            boolean kodPasuje = r.getKod().toLowerCase(Locale.ROOT).equals(szukane);
            boolean nazwaPasuje = r.getNazwa().toLowerCase(Locale.ROOT).contains(szukane);
            if (kodPasuje || nazwaPasuje) {
                return Optional.of(r);
            }
        }

        System.out.println("Nie znaleziono pasujacego rozkladu.");
        return Optional.empty();
    }
}