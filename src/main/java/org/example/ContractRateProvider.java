package org.example;

import java.math.BigDecimal;

public interface ContractRateProvider {
    BigDecimal getRate(ContractType contractType);
}
