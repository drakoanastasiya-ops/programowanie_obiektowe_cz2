package serwis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.Rozklad;

public class Rejestr {

    private final List<Rozklad> rozklady = new ArrayList<>();

    public void dodaj(Rozklad rozklad) {
        if (rozklad != null) {
            rozklady.add(rozklad);
        }
    }

    public List<Rozklad> pobierzWszystkie() {
        return Collections.unmodifiableList(rozklady);
    }
}