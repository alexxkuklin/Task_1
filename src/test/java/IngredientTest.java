import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTest {

    @ParameterizedTest
    @CsvSource({
            "SAUCE, Hot sauce, 100",
            "SAUCE, Sour cream, 200",
            "FILLING, Cutlet, 150",
            "FILLING, Cheese, 80"
    })
    void getNameShouldReturnCorrectName(String type, String name, float price) {
        Ingredient ingredient = new Ingredient(IngredientType.valueOf(type), name, price);
        assertEquals(name, ingredient.getName());
    }

    @ParameterizedTest
    @CsvSource({
            "SAUCE, Hot sauce, 100",
            "SAUCE, Sour cream, 200",
            "FILLING, Cutlet, 150",
            "FILLING, Cheese, 80"
    })
    void getPriceShouldReturnCorrectPrice(String type, String name, float price) {
        Ingredient ingredient = new Ingredient(IngredientType.valueOf(type), name, price);
        assertEquals(price, ingredient.getPrice(), 0.0001f);
    }

    @ParameterizedTest
    @CsvSource({
            "SAUCE, Hot sauce, 100, SAUCE",
            "SAUCE, Sour cream, 200, SAUCE",
            "FILLING, Cutlet, 150, FILLING",
            "FILLING, Cheese, 80, FILLING"
    })
    void getTypeShouldReturnCorrectType(String type, String name, float price, String expectedType) {
        Ingredient ingredient = new Ingredient(IngredientType.valueOf(type), name, price);
        assertEquals(IngredientType.valueOf(expectedType), ingredient.getType());
    }
}
