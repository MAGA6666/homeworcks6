import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class DiscountTest {
    private Discount discount;

    @BeforeEach
    void setUp() {
        discount = new Discount();
    }

    @ParameterizedTest
    @CsvSource({
            "0, обычный",
            "999, обычный",
            "1000, серебро",
            "4999, серебро",
            "5000, золото",
            "10000, золото"
    })
    void category_byBoundaries(int sum, String expected) {
        assertEquals(expected, discount.category(sum));
    }

    @ParameterizedTest
    @CsvSource({
            "1000, 0, 1000",
            "1000, 15, 850",
            "1000, 100, 0",
            "2000, 50, 1000"
    })
    void finalPrice_calculatesCorrectly(int sum, int percent, int expected) {
        assertEquals(expected, discount.finalPrice(sum, percent));
    }

    @Test
    void finalPrice_invalidPercent_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> discount.finalPrice(1000, 120));
        assertThrows(IllegalArgumentException.class, () -> discount.finalPrice(1000, -5));
    }

    @Test
    void methods_negativeSum_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> discount.finalPrice(-10, 10));
        assertThrows(IllegalArgumentException.class, () -> discount.category(-10));
        assertThrows(IllegalArgumentException.class, () -> discount.freeDelivery(-10));
    }
}