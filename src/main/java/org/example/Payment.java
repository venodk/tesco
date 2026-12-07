package org.example;

import java.math.BigDecimal;

public record Payment(long employeeID, BigDecimal weeklyPay) {
}
