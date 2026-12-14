import static org.junit.jupiter.api.Assertions.*;

import exceptions.AlreadyDefinedException;
import exceptions.NotDefinedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.List;

public class DictionaryTest {

    private Dictionary dictionary;

    @BeforeEach
    public void initDictionary (){
        dictionary = new DictionaryImpl();
    }

    @Test
    public void testDefineNewWord() throws NotDefinedException, AlreadyDefinedException {
        dictionary.defineWord("casa", "Edificio para vivir");

        List <String> definitions = dictionary.getDefinitions("casa");
        assertEquals(1, definitions.size());
        assertTrue(definitions.contains("Edificio para vivir"));
    }


    @Test
    public void testDefineDifferentWords() throws NotDefinedException, AlreadyDefinedException {
        dictionary.defineWord("casa", "Vivienda");
        dictionary.defineWord("perro", "Mamífero doméstico");

        List <String> casaDefinitions = dictionary.getDefinitions("casa");
        List <String> perroDefinitions = dictionary.getDefinitions("perro");

        assertEquals(1, casaDefinitions.size());
        assertEquals(1, perroDefinitions.size());
        assertTrue(casaDefinitions.contains("Vivienda"));
        assertTrue(perroDefinitions.contains("Mamífero doméstico"));
    }

    @Test
    public void testDefineSameWordMultipleTimes() throws NotDefinedException, AlreadyDefinedException {
        dictionary.defineWord("casa", "Vivienda");
        dictionary.defineWord("casa", "Edificio para vivir");

        List <String> definitions = dictionary.getDefinitions("casa");
        assertEquals(2, definitions.size());
        assertTrue(definitions.contains("Vivienda"));
        assertTrue(definitions.contains("Edificio para vivir"));
    }

    @Test
    public void testGetDefinitionWordEmptyDictionary() throws NotDefinedException {
        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("casa"));
    }

    @Test
    public void testGetNonDefinedWord () throws NotDefinedException, AlreadyDefinedException {
        dictionary.defineWord("casa", "Vivienda");

        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("perro"));
    }

    @Test
    public void testRepeatedDefinitions() throws NotDefinedException, AlreadyDefinedException {
        dictionary.defineWord("casa", "Vivienda");

        assertThrows(AlreadyDefinedException.class, () -> dictionary.defineWord("casa", "Vivienda"));

        List<String> definitions = dictionary.getDefinitions("casa");
        assertEquals(1, definitions.size());

    }

}
