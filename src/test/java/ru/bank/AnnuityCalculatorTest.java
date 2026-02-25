package ru.bank;

import java.math.BigDecimal;

public class AnnuityCalculatorTest {

    public static void main(String[] args) {

        BigDecimal principal = new BigDecimal("1000000.00");
        double annualRate = 12.0;
        int termMonths = 12;

        MonthlyPaymentInfo result = AnnuityCalculator.calculateFirstMonthPayment(principal, annualRate, termMonths);

        System.out.println("Месячный платеж: " + result.monthlyPayment());
        System.out.println("Проценты за первый месяц: " + result.interestPart());
        System.out.println("Погашение долга в первый месяц: " + result.principalPart());
        System.out.println("Остаток после первого месяца: " + result.remainingPrincipal());
    }
}
