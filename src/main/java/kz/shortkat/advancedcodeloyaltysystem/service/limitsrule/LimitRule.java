package kz.shortkat.advancedcodeloyaltysystem.service.limitsrule;

import kz.shortkat.advancedcodeloyaltysystem.LimitCheckResult;
import kz.shortkat.advancedcodeloyaltysystem.Payment;
import kz.shortkat.advancedcodeloyaltysystem.UserLimits;

import java.util.List;

public interface LimitRule {
    LimitCheckResult check(String userId, Payment payment, UserLimits userLimits, List<Payment> history);
}
