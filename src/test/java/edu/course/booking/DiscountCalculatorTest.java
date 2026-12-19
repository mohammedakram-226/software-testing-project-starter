package edu.course.booking;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DiscountCalculatorTest {

    @ParameterizedTest(name = "{0}, orders={1}, subscribed={2} -> {3}%")
    @CsvSource({
            "NEW,     3,  true,  7",
            "NEW,     0,  false, 5",
            "REGULAR, 4,  true,  10",
            "REGULAR, 10, false, 13",
            "PREMIUM, 5,  false, 10",
            "PREMIUM, 12, true,  15"
    })
    void pairwiseRows_returnExpectedDiscount(CustomerType type, int orders,
                                             boolean subscribed, int expected) {
        DiscountCalculator calculator = new DiscountCalculator();

        assertEquals(expected, calculator.calculate(type, orders, subscribed));
    }

    @Test
    void newCustomer_noOrders_notSubscribed_gets5Percent() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculate(CustomerType.NEW, 0, false);

        assertEquals(5, discount);
    }

    @Test
    void regularCustomer_fewOrders_subscribed_gets10Percent() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculate(CustomerType.REGULAR, 3, true);

        assertEquals(10, discount);
    }

    @Test
    void premiumCustomer_fewOrders_notSubscribed_gets10Percent() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculate(CustomerType.PREMIUM, 5, false);

        assertEquals(10, discount);
    }

    @Test
    void regularCustomer_tenOrders_notSubscribed_gets13Percent() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculate(CustomerType.REGULAR, 10, false);

        assertEquals(13, discount);
    }

    @Test
    void premiumCustomer_loyal_subscribed_isCappedAt15Percent() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculate(CustomerType.PREMIUM, 12, true);

        assertEquals(15, discount);
    }

    @Test
    void nullCustomerType_throwsIllegalArgumentException() {
        DiscountCalculator calculator = new DiscountCalculator();

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(null, 3, false));
    }

    @Test
    void negativeOrders_throwsIllegalArgumentException() {
        DiscountCalculator calculator = new DiscountCalculator();

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(CustomerType.REGULAR, -1, false));
    }

    @Test
    void newCustomer_tenOrders_isInfeasible_throwsIllegalArgumentException() {
        DiscountCalculator calculator = new DiscountCalculator();

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(CustomerType.NEW, 10, false));
    }

    @ParameterizedTest(name = "boundary: {0}, orders={1}, subscribed={2} -> {3}%")
    @CsvSource({
            "NEW,     9,  false, 5",
            "REGULAR, 9,  false, 8",
            "REGULAR, 10, false, 13",
            "PREMIUM, 9,  false, 10",
            "PREMIUM, 10, false, 15",
            "REGULAR, 10, true,  15"
    })
    void orderCountBoundary_9Versus10_loyaltyBonusAppliesFromTen(
            CustomerType type, int orders, boolean subscribed, int expected) {
        DiscountCalculator calculator = new DiscountCalculator();

        assertEquals(expected, calculator.calculate(type, orders, subscribed));
    }
}
