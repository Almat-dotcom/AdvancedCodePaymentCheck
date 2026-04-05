package kz.shortkat.advancedcodeloyaltysystem.service.limitsrule;

import kz.shortkat.advancedcodeloyaltysystem.LimitCheckResult;
import kz.shortkat.advancedcodeloyaltysystem.LimitExceededReason;
import kz.shortkat.advancedcodeloyaltysystem.Payment;
import kz.shortkat.advancedcodeloyaltysystem.UserLimits;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class DailyAmountLimitRule implements LimitRule {

    private final ZoneId zoneId;

    public DailyAmountLimitRule(ZoneId zoneId) {
        this.zoneId = zoneId;
    }

    @Override
    public LimitCheckResult check(String userId, Payment payment, UserLimits userLimits, List<Payment> history) {
        LocalDate paymentDay = payment.getTimestamp().atZone(zoneId).toLocalDate();

        BigDecimal totalForDay = history.stream()
                .filter(p -> p.getTimestamp().atZone(zoneId).toLocalDate().equals(paymentDay))
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal newTotal = totalForDay.add(payment.getAmount());

        if (newTotal.compareTo(userLimits.getDailyLimit()) > 0) {
            return LimitCheckResult.rejected(
                    LimitExceededReason.DAILY_LIMIT_EXCEEDED,
                    "Daily limit exceeded: currentDayTotal=" + totalForDay
                            + ", paymentAmount=" + payment.getAmount()
            );
        }
        return LimitCheckResult.allowed();
    }
}
