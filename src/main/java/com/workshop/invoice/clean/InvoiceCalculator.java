package com.workshop.invoice.clean;

import java.math.BigDecimal;
import java.util.Locale;

public class InvoiceCalculator {

    private static final BigDecimal VIP_DISCOUNT = new BigDecimal("0.07");
    private static final BigDecimal EMPLOYEE_DISCOUNT = new BigDecimal("0.15");
    private static final BigDecimal EMPLOYEE_BONUS_DISCOUNT = new BigDecimal("0.05");
    private static final BigDecimal PARTNER_DISCOUNT = new BigDecimal("0.10");
    private static final BigDecimal PARTNER_BONUS_DISCOUNT = new BigDecimal("0.02");
    private static final BigDecimal GOLD_PARTNER_DISCOUNT = new BigDecimal("0.20");
    private static final BigDecimal REGULAR_DISCOUNT = new BigDecimal("0.03");

    private static final BigDecimal SHIPPING_FEE = new BigDecimal("4.99");
    private static final BigDecimal VAT = new BigDecimal("0.18");

    public String calculate(CustomerType type, BigDecimal amount, String locale) {
        BigDecimal discounted = amount.subtract(discount(type, amount));
        BigDecimal subtotal = applyShipping(discounted, amount);
        BigDecimal total = applyTax(subtotal);
        return format(total, locale);
    }

    private BigDecimal discount(CustomerType type, BigDecimal amount) {
        return switch (type) {
            case VIP -> amount.multiply(VIP_DISCOUNT);
            case EMPLOYEE -> {
                BigDecimal base = amount.multiply(EMPLOYEE_DISCOUNT);
                if (amount.compareTo(new BigDecimal("1000")) > 0)
                    base = base.add(amount.multiply(EMPLOYEE_BONUS_DISCOUNT));
                yield base;
            }
            case PARTNER -> {
                BigDecimal base = amount.multiply(PARTNER_DISCOUNT);
                if (amount.compareTo(new BigDecimal("800")) > 0)
                    base = base.add(amount.multiply(PARTNER_BONUS_DISCOUNT));
                yield base;
            }
            case GOLD_PARTNER -> amount.multiply(GOLD_PARTNER_DISCOUNT);
            case REGULAR -> amount.compareTo(new BigDecimal("500")) > 0
                    ? amount.multiply(REGULAR_DISCOUNT)
                    : BigDecimal.ZERO;
        };
    }

    private BigDecimal applyShipping(BigDecimal discounted, BigDecimal original) {
        if (original.compareTo(new BigDecimal("50")) < 0) {
            return discounted.add(SHIPPING_FEE);
        }
        return discounted;
    }

    private BigDecimal applyTax(BigDecimal subtotal) {
        return subtotal.add(subtotal.multiply(VAT)).setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    private String format(BigDecimal amount, String locale) {
        if ("tr".equalsIgnoreCase(locale)) {
            return String.format(new Locale("tr","TR"), "%.2f TL", amount);
        }
        return String.format(Locale.US, "$%.2f", amount);
    }
}
