package kz.shortkat.advancedcodeloyaltysystem.service.paymenthistory;

import kz.shortkat.advancedcodeloyaltysystem.Payment;

import java.util.List;

public interface PaymentHistoryRepository {
    List<Payment> findByUserId(String userId);

    void save(String userId, Payment payment);
}
