import exceptions.AlreadyDefinedException;
import exceptions.NotDefinedException;

import java.util.List;

interface Dictionary {
    void defineWord(String word, String definition) throws AlreadyDefinedException;
    List<String> getDefinitions(String word) throws NotDefinedException;
}
