package com.governmentschool.lms.administration;

import java.math.BigDecimal;

public record FeeInvoice(String invoiceId, String learnerId, BigDecimal amountDue) {
}

