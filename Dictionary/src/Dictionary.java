import exceptions.NotDefinedException;

import java.util.List;

interface Dictionary {
    void defineWord(String word, String definition);
    List<String> getDefinitions(String word) throws NotDefinedException;
}
