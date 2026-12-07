package org.example;

import java.time.Duration;
import java.util.List;

public record Employee(long employeeID, ContractType contractType, List<Shift> shifts) {

    public Duration getPayableDuration() {
        return shifts.stream().map(Shift::getPayableDuration).reduce(Duration.ZERO, Duration::plus);
    }
}
