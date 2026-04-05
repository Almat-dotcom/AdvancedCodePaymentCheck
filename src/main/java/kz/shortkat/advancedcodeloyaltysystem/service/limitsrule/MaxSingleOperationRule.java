package kz.shortkat.advancedcodeloyaltysystem.service.limitsrule;

import kz.shortkat.advancedcodeloyaltysystem.LimitCheckResult;
import kz.shortkat.advancedcodeloyaltysystem.LimitExceededReason;
import kz.shortkat.advancedcodeloyaltysystem.Payment;
import kz.shortkat.advancedcodeloyaltysystem.UserLimits;

import java.math.BigDecimal;
import java.util.List;

public class MaxSingleOperationRule implements LimitRule {
    @Override
    public LimitCheckResult check(String userId, Payment payment, UserLimits userLimits, List<Payment> history) {
        BigDecimal maxLimit = userLimits.getMaxSingleOperationLimit();

        if (payment.getAmount().compareTo(maxLimit) > 0) {
            return LimitCheckResult.rejected(
                    LimitExceededReason.SINGLE_OPERATION_LIMIT_EXCEEDED,
                    "Single operation limit exceeded: amount=" + payment.getAmount()
            );
        }
        return LimitCheckResult.allowed();
    }
}
