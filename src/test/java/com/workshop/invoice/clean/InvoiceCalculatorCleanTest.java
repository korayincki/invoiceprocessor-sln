package com.workshop.invoice.clean;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class InvoiceCalculatorCleanTest {
    @Test
    void calculatesInvoiceForGoldPartner() {
        InvoiceCalculator calc = new InvoiceCalculator();
        String result = calc.calculate(CustomerType.GOLD_PARTNER, new BigDecimal("1000"), "en");
        assertTrue(result.startsWith("$"));
    }
}
