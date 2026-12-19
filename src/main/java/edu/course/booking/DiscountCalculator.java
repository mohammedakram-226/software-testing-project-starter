package edu.course.booking;

public class DiscountCalculator {

    private static final int MAX_DISCOUNT = 15;

    public int calculate(CustomerType type, int totalOrders, boolean subscribed) {
        if (type == null) {
            throw new IllegalArgumentException("Customer type must not be null");
        }
        if (totalOrders < 0) {
            throw new IllegalArgumentException("Total orders must not be negative");
        }
        if (type == CustomerType.NEW && totalOrders >= 10) {
            throw new IllegalArgumentException("NEW customer cannot have 10 or more orders");
        }

        int discount = 5;

        if (subscribed) {
            discount += 2;
        }

        if (type == CustomerType.REGULAR) {
            discount += 3;
        } else if (type == CustomerType.PREMIUM) {
            discount += 5;
        }

        if (totalOrders >= 10) {
            discount += 5;
        }

        return Math.min(discount, MAX_DISCOUNT);
    }
}