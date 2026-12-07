package org.example;

import java.math.BigDecimal;
import java.util.Map;

public class DefaultContractRateProvider implements ContractRateProvider {

    private final Map<ContractType, BigDecimal> HOURLY_RATES;

    // make it testable
    public DefaultContractRateProvider(Map<ContractType, BigDecimal> hourlyRates) {
        HOURLY_RATES = hourlyRates;
    }

    /*private final Map<ContractType, BigDecimal> HOURLY_RATES = Map.of(
            ContractType.PERMANENT, new BigDecimal("10.00"),
            ContractType.AGENCY, new BigDecimal("12.00"),
            ContractType.ZERO_HOURS, new BigDecimal("11.00")
    );*/

    @Override
    public BigDecimal getRate(ContractType contractType) {
        return HOURLY_RATES.getOrDefault(contractType, BigDecimal.ZERO);
    }
}
