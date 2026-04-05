package kz.shortkat.advancedcodeloyaltysystem.service.paymenthistory;

import kz.shortkat.advancedcodeloyaltysystem.Payment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryPaymentHistoryRepository implements PaymentHistoryRepository {
    private final Map<String, List<Payment>> storage = new HashMap<>();

    @Override
    public List<Payment> findByUserId(String userId) {
        return storage.getOrDefault(userId, new ArrayList<>());
    }

    @Override
    public void save(String userId, Payment payment) {
        storage.computeIfAbsent(userId, key -> new ArrayList<>()).add(payment);
    }
}
