package kz.shortkat.advancedcodeloyaltysystem.service;

import kz.shortkat.advancedcodeloyaltysystem.*;
import kz.shortkat.advancedcodeloyaltysystem.service.limitsrule.LimitRule;
import kz.shortkat.advancedcodeloyaltysystem.service.paymenthistory.PaymentHistoryRepository;
import kz.shortkat.advancedcodeloyaltysystem.service.userlimit.UserLimitsRepository;

import java.util.List;

public class PaymentLimitService {
    private final UserLimitsRepository userLimitsRepository;
    private final PaymentHistoryRepository paymentHistoryRepository;
    private final List<LimitRule> rules;

    public PaymentLimitService(UserLimitsRepository userLimitsRepository, PaymentHistoryRepository paymentHistoryRepository, List<LimitRule> rules) {
        this.userLimitsRepository = userLimitsRepository;
        this.paymentHistoryRepository = paymentHistoryRepository;
        this.rules = rules;
    }

    public LimitCheckResult checkPayment(String userId, Payment payment) {
        if (payment.getOperationType() != OperationType.DEBIT) {
            return LimitCheckResult.rejected(
                    LimitExceededReason.UNSUPPORTED_OPERATION_TYPE,
                    "Only DEBIT operations are supported"
            );
        }

        UserLimits userLimits = userLimitsRepository.findByUserId(userId);
        if (userLimits == null) {
            throw new IllegalArgumentException("Limits not found for userId=" + userId);
        }

        List<Payment> history = paymentHistoryRepository.findByUserId(userId);

        for (LimitRule rule : rules) {
            LimitCheckResult result = rule.check(userId, payment, userLimits, history);
            if (!result.isAllowed()) {
                return result;
            }
        }
        return LimitCheckResult.allowed();
    }
}
