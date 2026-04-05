package kz.shortkat.advancedcodeloyaltysystem;

import java.math.BigDecimal;

public class UserLimits {
    private BigDecimal dailyLimit;
    private BigDecimal maxSingleOperationLimit;

    public UserLimits(BigDecimal dailyLimit, BigDecimal maxSingleOperationLimit) {
        this.dailyLimit = dailyLimit;
        this.maxSingleOperationLimit = maxSingleOperationLimit;
    }

    public BigDecimal getDailyLimit() {
        return dailyLimit;
    }

    public void setDailyLimit(BigDecimal dailyLimit) {
        this.dailyLimit = dailyLimit;
    }

    public BigDecimal getMaxSingleOperationLimit() {
        return maxSingleOperationLimit;
    }

    public void setMaxSingleOperationLimit(BigDecimal maxSingleOperationLimit) {
        this.maxSingleOperationLimit = maxSingleOperationLimit;
    }
}
