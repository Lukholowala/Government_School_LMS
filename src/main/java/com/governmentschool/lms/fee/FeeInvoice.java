package com.governmentschool.lms.fee;

import java.math.BigDecimal;

public record FeeInvoice(String invoiceId, String studentId, BigDecimal amountDue) {
}

