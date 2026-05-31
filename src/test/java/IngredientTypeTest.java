import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTypeTest {

    @ParameterizedTest
    @CsvSource({
            "SAUCE, SAUCE",
            "FILLING, FILLING"
    })
    void valueOfShouldReturnCorrectEnumConstant(String input, String expected) {
        assertEquals(IngredientType.valueOf(expected), IngredientType.valueOf(input));
    }
}
