package main;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ParcelTest {
    static StandardParcel standardParcel;
    static FragileParcel fragileParcel;
    static PerishableParcel perishableParcel;

    @BeforeAll
    static void beforeAll() {
        standardParcel = new StandardParcel("Стандартная посылка", 150, "Новгород", 5);
        fragileParcel = new FragileParcel("Хрупкая посылка", 300, "Москва", 20);
        perishableParcel = new PerishableParcel("Скоропортящаяся посылка", 250, "Сочи", 15, 7);
    }

    @Test
    void shouldReturnCorrectValueForStandardParcel() {
        int expected = 2 * 150;
        int result = standardParcel.calculateDeliveryCost();
        assertEquals(expected, result, "Неверная стоимость для стандартной посылки");
    }

    @Test
    void shouldReturnCorrectValueForFragileParcel() {
        int expected = 4 * 300;
        int result = fragileParcel.calculateDeliveryCost();
        assertEquals(expected, result, "Неверная стоимость для хрупкой посылки");
    }

    @Test
    void shouldReturnCorrectValueForPerishableParcel() {
        int expected = 3 * 250;
        int result = perishableParcel.calculateDeliveryCost();
        assertEquals(expected, result, "Неверная стоимость для скоропортящийся посылки");
    }

    @Test
    void shouldReturnFalseForValueToday22() {
        boolean result = perishableParcel.isExpired(22);
        assertFalse(result, "Посылка не должна быть испорченной в последний день срока");
    }

    @Test
    void shouldReturnFalseForValueToday21() {
        boolean result = perishableParcel.isExpired(21);
        assertFalse(result, "Посылка не должна быть испорчена");
    }

    @Test
    void shouldReturnTrueForValueToday23() {
        boolean result = perishableParcel.isExpired(23);
        assertTrue(result, "Посылка должна быть испорчена");
    }
}
