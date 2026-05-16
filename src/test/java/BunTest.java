import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import praktikum.Bun;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {

    @ParameterizedTest
    @CsvSource({
            "Black bun, 100",
            "White bun, 200",
            "Red bun, 300",
            "Custom bun, 0"
    })
    void getNameShouldReturnCorrectName(String name, float price) {
        Bun bun = new Bun(name, price);
        assertEquals(name, bun.getName());
    }

    @ParameterizedTest
    @CsvSource({
            "Black bun, 100",
            "White bun, 200",
            "Red bun, 300"
    })
    void getPriceShouldReturnCorrectPrice(String name, float price) {
        Bun bun = new Bun(name, price);
        assertEquals(price, bun.getPrice(), 0.0001f);
    }
}
