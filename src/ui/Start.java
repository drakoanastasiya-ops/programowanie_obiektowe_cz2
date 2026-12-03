package ui;

import java.util.Scanner;
import model.Jednostajny;
import model.Normalny;
import serwis.Menadzer;
import serwis.Rejestr;
import wybor.WyborPoNazwie;
import wybor.WyborRozkladu;
import wybor.WyborZListy;

public class Start {

    public static void main(String[] args) {
        Rejestr rejestr = new Rejestr();
        rejestr.dodaj(new Normalny());
        rejestr.dodaj(new Jednostajny());

        try (Scanner scanner = new Scanner(System.in)) {
            WyborRozkladu wyborZListy = new WyborZListy(scanner);
            WyborRozkladu wyborPoNazwie = new WyborPoNazwie(scanner);
            Menadzer menadzer = new Menadzer(rejestr, wyborZListy);

            System.out.println("=== Narzedzie do analizy rozkladow prawdopodobienstwa ===");
            System.out.println("Etap 1: Wybor rozkladu prawdopodobienstwa");

            boolean dziala = true;
            while (dziala) {
                System.out.println("\nMenu:");
                System.out.println("1. Wybierz rozklad z listy");
                System.out.println("2. Wybierz rozklad po kodzie lub nazwie");
                System.out.println("3. Pokaz wybrany rozklad");
                System.out.println("0. Zakoncz");
                System.out.print("Wybierz opcje: ");

                String opcja = scanner.nextLine().trim();
                switch (opcja) {
                    case "1":
                        menadzer.ustawWybor(wyborZListy);
                        menadzer.wybierzRozklad();
                        break;
                    case "2":
                        menadzer.ustawWybor(wyborPoNazwie);
                        menadzer.wybierzRozklad();
                        break;
                    case "3":
                        menadzer.getAktywny().ifPresentOrElse(
                            r -> System.out.println("\n" + r.podsumowanie()),
                            () -> System.out.println("\nNie wybrano jeszcze rozkladu.")
                        );
                        break;
                    case "0":
                        dziala = false;
                        System.out.println("Koniec programu.");
                        break;
                    default:
                        System.out.println("Niepoprawna opcja.");
                        break;
                }
            }
        }
    }
}