package com.LoanManagementSystem.Utility;

public class NumberGenerator {

    private NumberGenerator() {
    }

    public static String generateCustomerNumber(Long id) {
        return String.format("CUS%06d", id);
    }

    public static String generateLoanNumber(Long id) {
        return String.format("LN%06d", id);
    }

    public static String generateApplicationNumber(Long id) {
        return String.format("APP%06d", id);
    }

    public static String generatePaymentNumber(Long id) {
        return String.format("PAY%06d", id);
    }

    public static String generateReceiptNumber(Long id) {
        return String.format("REC%06d", id);
    }

    public static String generateDocumentNumber(Long id) {
        return String.format("DOC%06d", id);
    }

    public static String generateEmiNumber(Long id) {
        return String.format("EMI%06d", id);
    }

    public static String generateNotificationNumber(Long id) {
        return String.format("NOT%06d", id);
    }

}