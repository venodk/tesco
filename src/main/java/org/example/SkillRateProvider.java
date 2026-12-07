package org.example;

import java.math.BigDecimal;

public interface SkillRateProvider {
    BigDecimal getRate(SkillType skillType);
}
