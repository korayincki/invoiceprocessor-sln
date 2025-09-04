# 🧾 Invoice Processor (Clean Solution)

This is the **refactored clean version** of the Invoice Processor.  
It demonstrates the use of **enums, constants, and separation of concerns**.

---

## Design
- `CustomerType` enum replaces integer codes
- `InvoiceCalculator` methods handle:
  - Discount calculation
  - Shipping fee
  - VAT application
  - Output formatting
- Named constants remove magic numbers

---

## Benefits
- Easier to understand and maintain
- Adding new customer types is isolated (add enum + discount rule)
- No duplication between promotion and calculation logic
- Locale formatting is separated from business logic

---

## Example
```java
InvoiceCalculator calc = new InvoiceCalculator();
String result = calc.calculate(CustomerType.GOLD_PARTNER, new BigDecimal("1000"), "en");
System.out.println(result); // $944.00
```
