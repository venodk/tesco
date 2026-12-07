package org.example;

import java.time.Duration;

public record Shift(long shiftID, SkillType skill, Duration duration, Duration unpaidBreak) {

    public Duration getPayableDuration() {
        Duration payable = duration.minus(unpaidBreak);
        return payable.isNegative() ? Duration.ZERO : payable;
    }
}
