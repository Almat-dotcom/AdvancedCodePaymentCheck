package kz.shortkat.advancedcodeloyaltysystem.service.userlimit;

import kz.shortkat.advancedcodeloyaltysystem.UserLimits;

import java.util.HashMap;
import java.util.Map;

public class InMemoryUserLimitRepository implements UserLimitsRepository {
    private final Map<String, UserLimits> storage = new HashMap<>();

    public void save(String userId, UserLimits userLimit) {
        storage.put(userId, userLimit);
    }

    @Override
    public UserLimits findByUserId(String userId) {
        return storage.get(userId);
    }
}
