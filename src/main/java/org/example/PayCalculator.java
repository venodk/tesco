package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PayCalculator {

    private static final BigDecimal SECONDS_PER_HOUR = BigDecimal.valueOf(3600);
    private static final int CURRENCY_SCALE = 2;
    private static final int INTERMEDIATE_SCALE = 6;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    private final ContractRateProvider contractRateProvider;
    private final SkillRateProvider skillRateProvider;

    public PayCalculator(ContractRateProvider contractRateProvider, SkillRateProvider skillRateProvider) {
        this.contractRateProvider = contractRateProvider;
        this.skillRateProvider = skillRateProvider;
    }

    public List<Payment> calculateWeeklyPayment(List<Employee> employees) {
        return employees.stream().map(this::calculatePayment).toList();
    }

    private Payment calculatePayment(Employee employee) {
        Duration totalPayableDuration = employee.getPayableDuration();
        if (totalPayableDuration.isZero()) {
            return new Payment(employee.employeeID(), BigDecimal.ZERO.setScale(CURRENCY_SCALE, ROUNDING_MODE));
        }

        BigDecimal contractPay = calculateContractPay(totalPayableDuration, employee.contractType());
        BigDecimal skillPay = calculateSkillPay(employee);
        BigDecimal totalPay = contractPay.add(skillPay).setScale(CURRENCY_SCALE, ROUNDING_MODE);

        return new Payment(employee.employeeID(), totalPay);
    }

    private BigDecimal calculateContractPay(Duration payableDuration, ContractType contractType) {
        BigDecimal contractRate = contractRateProvider.getRate(contractType);
        return calculatePay(payableDuration, contractRate);
    }

    private BigDecimal calculateSkillPay(Employee employee) {
        Map<SkillType, Duration> durationBySkill = employee.shifts().stream()
                .collect(Collectors.groupingBy(
                        Shift::skill,
                        Collectors.reducing(Duration.ZERO, Shift::getPayableDuration, Duration::plus)
                ));

        return durationBySkill.entrySet().stream()
                .filter(entry -> !entry.getValue().isZero())
                .map(entry -> calculatePay(entry.getValue(), skillRateProvider.getRate(entry.getKey())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal calculatePay(Duration duration, BigDecimal hourlyRate) {
        if (duration.isZero() || hourlyRate.signum() == 0) {
            return BigDecimal.ZERO;
        }
        return hourlyRate
                .multiply(BigDecimal.valueOf(duration.toSeconds()))
                .divide(SECONDS_PER_HOUR, INTERMEDIATE_SCALE, ROUNDING_MODE);
    }
}
