package wybor;

import java.util.List;
import java.util.Optional;
import model.Rozklad;

public interface WyborRozkladu {

    Optional<Rozklad> wybierz(List<Rozklad> rozklady);
}