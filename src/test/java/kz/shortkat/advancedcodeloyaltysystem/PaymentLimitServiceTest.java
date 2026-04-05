package kz.shortkat.advancedcodeloyaltysystem;

import kz.shortkat.advancedcodeloyaltysystem.service.PaymentLimitService;
import kz.shortkat.advancedcodeloyaltysystem.service.limitsrule.DailyAmountLimitRule;
import kz.shortkat.advancedcodeloyaltysystem.service.limitsrule.MaxSingleOperationRule;
import kz.shortkat.advancedcodeloyaltysystem.service.paymenthistory.InMemoryPaymentHistoryRepository;
import kz.shortkat.advancedcodeloyaltysystem.service.userlimit.InMemoryUserLimitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZoneId;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentLimitServiceTest {
    private InMemoryUserLimitRepository userLimitsRepository;
    private InMemoryPaymentHistoryRepository paymentHistoryRepository;
    private PaymentLimitService service;

    @BeforeEach
    void setUp() {
        userLimitsRepository = new InMemoryUserLimitRepository();
        paymentHistoryRepository = new InMemoryPaymentHistoryRepository();

        service = new PaymentLimitService(
                userLimitsRepository,
                paymentHistoryRepository,
                List.of(
                        new MaxSingleOperationRule(),
                        new DailyAmountLimitRule(ZoneId.of("Asia/Almaty"))
                )
        );
    }

    @Test
    void shouldAllow() {
        String userId = "user-1";
        userLimitsRepository.save(userId,
                new UserLimits(
                        new BigDecimal("10000.00"),
                        new BigDecimal("5000.00")
                ));

        paymentHistoryRepository.save(
                userId,
                new Payment(
                        new BigDecimal("2000.00"),
                        OperationType.DEBIT,
                        Instant.parse("2026-04-04T08:00:00Z")
                )
        );

        Payment newPayment = new Payment(
                new BigDecimal("3000.00"),
                OperationType.DEBIT,
                Instant.parse("2026-04-04T10:00:00Z")
        );

        LimitCheckResult result = service.checkPayment(userId, newPayment);

        assertTrue(result.isAllowed());
        assertNull(result.getReason());
    }

    @Test
    void shouldRejectWhenSingleOperationLimitExceeded() {
        String userId = "user-1";

        userLimitsRepository.save(
                userId,
                new UserLimits(
                        new BigDecimal("10000.00"),
                        new BigDecimal("5000.00")
                )
        );

        Payment newPayment = new Payment(
                new BigDecimal("6000.00"),
                OperationType.DEBIT,
                Instant.parse("2026-04-04T10:00:00Z")
        );

        LimitCheckResult result = service.checkPayment(userId, newPayment);

        assertFalse(result.isAllowed());
        assertEquals(LimitExceededReason.SINGLE_OPERATION_LIMIT_EXCEEDED, result.getReason());
    }

    @Test
    void shouldRejectWhenDailyLimitExceeded() {
        String userId = "user-1";

        userLimitsRepository.save(
                userId,
                new UserLimits(
                        new BigDecimal("10000.00"),
                        new BigDecimal("7000.00")
                )
        );

        paymentHistoryRepository.save(
                userId,
                new Payment(
                        new BigDecimal("4000.00"),
                        OperationType.DEBIT,
                        Instant.parse("2026-04-04T08:00:00Z")
                )
        );

        paymentHistoryRepository.save(
                userId,
                new Payment(
                        new BigDecimal("5000.00"),
                        OperationType.DEBIT,
                        Instant.parse("2026-04-04T09:00:00Z")
                )
        );

        Payment newPayment = new Payment(
                new BigDecimal("2000.00"),
                OperationType.DEBIT,
                Instant.parse("2026-04-04T11:00:00Z")
        );

        LimitCheckResult result = service.checkPayment(userId, newPayment);

        assertFalse(result.isAllowed());
        assertEquals(LimitExceededReason.DAILY_LIMIT_EXCEEDED, result.getReason());
    }
}
