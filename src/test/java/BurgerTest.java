import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BurgerTest {

    private Burger burger;

    @Mock
    private Bun bunMock;

    @Mock
    private Ingredient ingredient1Mock;

    @Mock
    private Ingredient ingredient2Mock;

    @BeforeEach
    void setUp() {
        burger = new Burger();
        burger.setBuns(bunMock);
        burger.ingredients.clear();
    }

    @Test
    void setBunsShouldStoreBun() {
        assertSame(bunMock, burger.bun);
    }

    @Test
    void addIngredientShouldIncreaseListSize() {
        int initialSize = burger.ingredients.size();
        burger.addIngredient(ingredient1Mock);
        assertEquals(initialSize + 1, burger.ingredients.size());
        assertSame(ingredient1Mock, burger.ingredients.get(initialSize));
    }

    @Test
    void removeIngredientShouldDecreaseListSize() {
        burger.addIngredient(ingredient1Mock);
        burger.addIngredient(ingredient2Mock);
        assertEquals(2, burger.ingredients.size());

        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size());
        assertSame(ingredient2Mock, burger.ingredients.get(0));
    }

    @Test
    void moveIngredientShouldChangeOrder() {
        burger.addIngredient(ingredient1Mock);
        burger.addIngredient(ingredient2Mock);
        burger.moveIngredient(1, 0);
        assertSame(ingredient2Mock, burger.ingredients.get(0));
        assertSame(ingredient1Mock, burger.ingredients.get(1));
    }

    @Test
    void getPriceShouldSumBunPriceDoubleAndIngredients() {
        when(bunMock.getPrice()).thenReturn(50.0f);
        when(ingredient1Mock.getPrice()).thenReturn(30.0f);
        when(ingredient2Mock.getPrice()).thenReturn(20.0f);

        burger.addIngredient(ingredient1Mock);
        burger.addIngredient(ingredient2Mock);

        float expected = 50.0f * 2 + 30.0f + 20.0f;
        assertEquals(expected, burger.getPrice(), 0.0001f);
    }

    @Test
    void getReceiptShouldContainBunAndIngredientsAndPrice() {
        when(bunMock.getName()).thenReturn("Black bun");
        when(bunMock.getPrice()).thenReturn(100.0f);

        when(ingredient1Mock.getName()).thenReturn("Hot sauce");
        when(ingredient1Mock.getPrice()).thenReturn(50.0f);
        when(ingredient1Mock.getType()).thenReturn(IngredientType.SAUCE);

        when(ingredient2Mock.getName()).thenReturn("Cutlet");
        when(ingredient2Mock.getPrice()).thenReturn(80.0f);
        when(ingredient2Mock.getType()).thenReturn(IngredientType.FILLING);

        burger.addIngredient(ingredient1Mock);
        burger.addIngredient(ingredient2Mock);

        String receipt = burger.getReceipt();

        // Проверка верхней булки
        assertTrue(receipt.contains("(==== Black bun ====)"));

        // Проверка соуса (название с заглавной буквы Hot)
        assertTrue(receipt.contains("= sauce Hot sauce ="));

        // Проверка начинки (название с заглавной буквы Cutlet)
        assertTrue(receipt.contains("= filling Cutlet ="));

        // Проверка цены (запятая или точка)
        boolean hasPriceDot = receipt.contains("Price: 330.000000");
        boolean hasPriceComma = receipt.contains("Price: 330,000000");

        assertTrue(hasPriceDot || hasPriceComma);
    }

    private static Stream<Arguments> removeIngredientParams() {
        return Stream.of(
                Arguments.of(0, 2),
                Arguments.of(1, 2),
                Arguments.of(2, 2)
        );
    }

    @ParameterizedTest
    @MethodSource("removeIngredientParams")
    void removeIngredientByIndexShouldChangeSize(int indexToRemove, int expectedSize) {
        Burger testBurger = new Burger();
        testBurger.setBuns(new Bun("bun", 10));
        testBurger.addIngredient(new Ingredient(IngredientType.SAUCE, "s1", 10));
        testBurger.addIngredient(new Ingredient(IngredientType.FILLING, "f1", 20));
        testBurger.addIngredient(new Ingredient(IngredientType.SAUCE, "s2", 30));

        testBurger.removeIngredient(indexToRemove);
        assertEquals(expectedSize, testBurger.ingredients.size());
    }

    private static Stream<Arguments> moveIngredientParams() {
        return Stream.of(
                Arguments.of(0, 1, new String[]{"i2", "i1", "i3"}),
                Arguments.of(2, 0, new String[]{"i3", "i1", "i2"}),
                Arguments.of(1, 2, new String[]{"i1", "i3", "i2"})
        );
    }

    @ParameterizedTest
    @MethodSource("moveIngredientParams")
    void moveIngredientShouldRearrangeOrder(int fromIndex, int toIndex, String[] expectedNames) {
        Burger testBurger = new Burger();
        testBurger.setBuns(new Bun("bun", 10));
        testBurger.addIngredient(new Ingredient(IngredientType.SAUCE, "i1", 10));
        testBurger.addIngredient(new Ingredient(IngredientType.FILLING, "i2", 20));
        testBurger.addIngredient(new Ingredient(IngredientType.SAUCE, "i3", 30));

        testBurger.moveIngredient(fromIndex, toIndex);

        for (int i = 0; i < expectedNames.length; i++) {
            assertEquals(expectedNames[i], testBurger.ingredients.get(i).getName());
        }
    }
}
