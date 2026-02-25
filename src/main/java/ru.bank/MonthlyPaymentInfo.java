package ru.bank;

import java.math.BigDecimal;

/**
 * DTO с информацией о первом месяце выплат
 */
public record MonthlyPaymentInfo(
        BigDecimal monthlyPayment,
        BigDecimal interestPart,
        BigDecimal principalPart,
        BigDecimal remainingPrincipal
) {
}