package kz.shortkat.advancedcodeloyaltysystem;

import kz.shortkat.advancedcodeloyaltysystem.service.PaymentLimitService;
import kz.shortkat.advancedcodeloyaltysystem.service.limitsrule.DailyAmountLimitRule;
import kz.shortkat.advancedcodeloyaltysystem.service.limitsrule.MaxSingleOperationRule;
import kz.shortkat.advancedcodeloyaltysystem.service.paymenthistory.InMemoryPaymentHistoryRepository;
import kz.shortkat.advancedcodeloyaltysystem.service.userlimit.InMemoryUserLimitRepository;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZoneId;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        InMemoryUserLimitRepository userLimitsRepository = new InMemoryUserLimitRepository();
        InMemoryPaymentHistoryRepository paymentHistoryRepository = new InMemoryPaymentHistoryRepository();

        String userId = "user-1";

        userLimitsRepository.save(
                userId,
                new UserLimits(
                        new BigDecimal("10000.00"),
                        new BigDecimal("5000.00")
                )
        );

        paymentHistoryRepository.save(
                userId,
                new Payment(
                        new BigDecimal("2000.00"),
                        OperationType.DEBIT,
                        Instant.parse("2026-04-04T10:00:00Z")
                )
        );

        PaymentLimitService service = new PaymentLimitService(
                userLimitsRepository,
                paymentHistoryRepository,
                List.of(
                        new MaxSingleOperationRule(),
                        new DailyAmountLimitRule(ZoneId.of("Asia/Almaty"))
                )
        );

        Payment payment1 = new Payment(
                new BigDecimal("4000.00"),
                OperationType.DEBIT,
                Instant.parse("2026-04-04T12:00:00Z")
        );

        LimitCheckResult result1 = service.checkPayment(userId, payment1);
        System.out.println("payment1 allowed = " + result1.isAllowed());
        System.out.println("payment1 reason = " + result1.getReason());
        System.out.println("payment1 message = " + result1.getMessage());

        Payment payment2 = new Payment(
                new BigDecimal("6000.00"),
                OperationType.DEBIT,
                Instant.parse("2026-04-04T12:30:00Z")
        );

        LimitCheckResult result2 = service.checkPayment(userId, payment2);
        System.out.println("payment2 allowed = " + result2.isAllowed());
        System.out.println("payment2 reason = " + result2.getReason());
        System.out.println("payment2 message = " + result2.getMessage());

        Payment payment3 = new Payment(
                new BigDecimal("5000.00"),
                OperationType.DEBIT,
                Instant.parse("2026-04-04T13:00:00Z")
        );

        LimitCheckResult result3 = service.checkPayment(userId, payment3);
        System.out.println("payment3 allowed = " + result3.isAllowed());
        System.out.println("payment3 reason = " + result3.getReason());
        System.out.println("payment3 message = " + result3.getMessage());
    }
}
