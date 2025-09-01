import com.br.brunomp57.services.AnagramCreateService;
import com.br.brunomp57.services.AnagramService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;



public class AnagramCreateTest {

    private final AnagramService anc = new AnagramCreateService();


    @DisplayName("Deve criar o anagrama somente com letras válidas)")
    @Test
    void shouldCreateAnagramForValidLetters() {
        var result = anc.create("{a,b,c}");
        assertEquals(6, result.size());
        assertEquals(
                List.of("abc", "acb", "bac", "bca", "cab", "cba"),
                result
        );
    }

    @DisplayName("Deve rejeitar caracteres não-letra (dígitos, símbolos)")
    @Test
    void shouldRejectNonLetterCharacters() {
        var ex = assertThrows(IllegalArgumentException.class, () -> anc.create("a3***c"));
        assertTrue(ex.getMessage().toLowerCase().contains("apenas letras"));
    }

    @DisplayName("Deve aceitar vírgulas e colchetes)")
    @Test
    void ShouldAcceptsBracesAndCommas() {
        var withBraces = anc.create("{a,b,c}");
        var plain = anc.create("abc");
        assertEquals(plain, withBraces);
    }

}
