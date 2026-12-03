package ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import model.Dwumianowe;
import model.Jednostajny;
import model.Normalny;
import model.Poissona;
import model.Rozklad;
import model.Wykladniczy;
import serwis.Analizator;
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
        rejestr.dodaj(new Wykladniczy());
        rejestr.dodaj(new Poissona());
        rejestr.dodaj(new Dwumianowe());

        Analizator analizator = new Analizator();
        Random rng = new Random();

        try (Scanner scanner = new Scanner(System.in)) {
            WyborRozkladu wyborZListy = new WyborZListy(scanner);
            WyborRozkladu wyborPoNazwie = new WyborPoNazwie(scanner);
            Menadzer menadzer = new Menadzer(rejestr, wyborZListy);

            System.out.println("=== Narzedzie do analizy rozkladow prawdopodobienstwa ===");

            boolean dziala = true;
            while (dziala) {
                System.out.println("\nMenu:");
                System.out.println("1. Wybierz rozklad z listy");
                System.out.println("2. Wybierz rozklad po kodzie lub nazwie");
                System.out.println("3. Pokaz wybrany rozklad i charakterystyki");
                System.out.println("4. Zmien parametr aktywnego rozkladu");
                System.out.println("5. Oblicz gestosc / prawdopodobienstwo w punkcie x");
                System.out.println("6. Generuj probke i porownaj z teoria");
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
                    case "4":
                        zmienParametr(scanner, menadzer);
                        break;
                    case "5":
                        obliczWPunkcie(scanner, menadzer);
                        break;
                    case "6":
                        generujIPorownaj(scanner, menadzer, analizator, rng);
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

    private static void zmienParametr(Scanner scanner, Menadzer menadzer) {
        Rozklad rozklad = menadzer.getAktywny().orElse(null);
        if (rozklad == null) {
            System.out.println("Najpierw wybierz rozklad.");
            return;
        }

        List<String> klucze = new ArrayList<>(rozklad.getParametry().keySet());
        System.out.println("\nParametry rozkladu " + rozklad.getNazwa() + ":");
        for (int i = 0; i < klucze.size(); i++) {
            String k = klucze.get(i);
            System.out.printf("%d. %s = %s%n", i + 1, k, rozklad.getParametry().get(k));
        }
        System.out.print("Wybierz numer parametru: ");
        int idx;
        try {
            idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
        } catch (NumberFormatException e) {
            System.out.println("Niepoprawny numer.");
            return;
        }

        if (idx < 0 || idx >= klucze.size()) {
            System.out.println("Numer poza zakresem.");
            return;
        }

        String klucz = klucze.get(idx);
        System.out.print("Podaj nowa wartosc: ");
        double wartosc;
        try {
            wartosc = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            System.out.println("Niepoprawna liczba.");
            return;
        }

        if (rozklad.ustawParametr(klucz, wartosc)) {
            System.out.println("Zaktualizowano parametr.");
            System.out.println(rozklad.podsumowanie());
        } else {
            System.out.println("Nie udalo sie ustawic wartosci. " + rozklad.opisBleduParametrow());
        }
    }

    private static void obliczWPunkcie(Scanner scanner, Menadzer menadzer) {
        Rozklad rozklad = menadzer.getAktywny().orElse(null);
        if (rozklad == null) {
            System.out.println("Najpierw wybierz rozklad.");
            return;
        }
        System.out.print("Podaj wartosc x: ");
        double x;
        try {
            x = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            System.out.println("Niepoprawna liczba.");
            return;
        }
        double wynik = rozklad.gestoscLubPrawdopodobienstwo(x);
        System.out.printf("Wartosc funkcji dla x = %.4f: %.6f%n", x, wynik);
    }

    private static void generujIPorownaj(Scanner scanner, Menadzer menadzer, Analizator analizator, Random rng) {
        Rozklad rozklad = menadzer.getAktywny().orElse(null);
        if (rozklad == null) {
            System.out.println("Najpierw wybierz rozklad.");
            return;
        }
        System.out.print("Podaj liczebnosc probki (np. 1000): ");
        int n;
        try {
            n = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Niepoprawna liczba calkowita.");
            return;
        }
        if (n <= 0) {
            System.out.println("Liczebnosc probki musi byc wieksza od zera.");
            return;
        }
        System.out.println(analizator.porownajTeorieZProbka(rozklad, n, rng));
    }
}