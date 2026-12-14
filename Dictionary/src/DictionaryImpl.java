import exceptions.AlreadyDefinedException;
import exceptions.NotDefinedException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DictionaryImpl implements Dictionary {
    private Map<String, List<String>> entries = new HashMap<>();

    @Override
    public void defineWord(String word, String definition) throws AlreadyDefinedException {
        List<String> definitions = entries.computeIfAbsent(word, k -> new ArrayList<>());
        if (definitions.contains(definition)) {
            throw new AlreadyDefinedException("Definition already exists for: " + word);
        }
        definitions.add(definition);
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        if (!entries.containsKey(word)) {
            throw new NotDefinedException("Word not defined: " + word);
        }
        return new ArrayList<>(entries.get(word));
    }
}