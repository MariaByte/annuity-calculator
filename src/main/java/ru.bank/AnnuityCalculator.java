package ru.bank;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class AnnuityCalculator {

    private static final int RATE_ACCURACY = 10;
    private static final int MONEY_ACCURACY = 2;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_EVEN;

    public static MonthlyPaymentInfo calculateFirstMonthPayment(
            BigDecimal principal,
            double annualRatePercent,
            int termMonths
    ) {
        if (principal == null || principal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма кредита должна быть > 0");
        }

        if (termMonths <= 0) {
            throw new IllegalArgumentException("Срок должен быть > 0");
        }

        BigDecimal annualRate = BigDecimal.valueOf(annualRatePercent);
        BigDecimal monthlyRate = annualRate
                .divide(BigDecimal.valueOf(12), RATE_ACCURACY, ROUNDING_MODE)
                .divide(BigDecimal.valueOf(100), RATE_ACCURACY, ROUNDING_MODE);

        BigDecimal onePlusRate = BigDecimal.ONE.add(monthlyRate);
        BigDecimal power = onePlusRate.pow(termMonths);

        BigDecimal numerator = monthlyRate.multiply(power);

        BigDecimal annuityFactor = numerator.divide(
                power.subtract(BigDecimal.ONE),
                RATE_ACCURACY,
                ROUNDING_MODE
        );

        BigDecimal monthlyPayment = principal.multiply(annuityFactor).setScale(MONEY_ACCURACY, ROUNDING_MODE);

        BigDecimal interestPart = principal.multiply(monthlyRate).setScale(MONEY_ACCURACY, ROUNDING_MODE);

        if (monthlyPayment.compareTo(interestPart) < 0) {
            throw new IllegalArgumentException("Платёж не включает проценты");
        }

        BigDecimal principalPart = monthlyPayment.subtract(interestPart).setScale(MONEY_ACCURACY, ROUNDING_MODE);

        BigDecimal remainingPrincipal = principal.subtract(principalPart).setScale(MONEY_ACCURACY, ROUNDING_MODE);

        if (principalPart.add(interestPart).compareTo(monthlyPayment) != 0) {
            throw new IllegalStateException("principalPart + interestPart = monthlyPayment с учётом округления");
        }

        return new MonthlyPaymentInfo(
                monthlyPayment,
                interestPart,
                principalPart,
                remainingPrincipal
        );
    }
}