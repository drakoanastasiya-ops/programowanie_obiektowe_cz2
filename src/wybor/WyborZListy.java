package wybor;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import model.Rozklad;

public class WyborZListy implements WyborRozkladu {

    private final Scanner scanner;

    public WyborZListy(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Optional<Rozklad> wybierz(List<Rozklad> rozklady) {
        if (rozklady.isEmpty()) {
            System.out.println("Brak dostepnych rozkladow.");
            return Optional.empty();
        }

        System.out.println("\n--- Dostepne rozklady ---");
        for (int i = 0; i < rozklady.size(); i++) {
            Rozklad r = rozklady.get(i);
            System.out.printf("%d. %s (%s)%n", i + 1, r.getNazwa(), r.getKod());
        }
        System.out.print("Wybierz numer: ");

        String linia = scanner.nextLine().trim();
        try {
            int idx = Integer.parseInt(linia) - 1;
            if (idx >= 0 && idx < rozklady.size()) {
                return Optional.of(rozklady.get(idx));
            }
        } catch (NumberFormatException ignored) {
            // Obsluzone ponizej
        }

        System.out.println("Niepoprawny numer.");
        return Optional.empty();
    }
}