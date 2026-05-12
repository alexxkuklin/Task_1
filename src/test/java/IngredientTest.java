import org.junit.jupiter.api.Test;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static praktikum.IngredientType.SAUCE;

public class IngredientTest {
    private Ingredient ingredient = new Ingredient(SAUCE, "IngredientName", 20.0f);

    @Test
    public void getPrice() {
        String result = ingredient.getName();
        assertEquals("IngredientName", result);
    }

    @Test
    public void getName() {
        float result = ingredient.getPrice();
        assertEquals(20.0f, result, 0.05f);
    }

    @Test
    public void getType() {
        IngredientType result = ingredient.getType();
        assertEquals(SAUCE, result);
    }
}
